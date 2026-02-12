package com.rkt.app.mail;

import com.rkt.app.entity.MailTemplateEntity;
import com.rkt.app.exception.GeneralException;
import com.rkt.app.repository.AssetRepository;
import com.rkt.app.repository.MailTemplateRepository;
import com.rkt.app.repository.UserRepository;
import jakarta.transaction.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

@Component
public class AssetUtil {
    @Autowired
    private AssetRepository assetRepository;

    @Autowired
    private MailService mailService;

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private MailTemplateRepository mailTemplateRepository;

    @Transactional
    public void sendAssetInfoMailToUsers(List<Long> userIdArray) {
        MailTemplateEntity mailTemplateEntity = mailTemplateRepository.findByCode(2)
                .orElseThrow(() -> new GeneralException("Mail template not found"));

        // Step 2: Fetch asset information along with user emails
        List<Map<String, Object>> assetInfo = assetRepository.getAssetInfo(userIdArray);

        // Step 3: Group assets by user email
        Map<String, List<Map<String, Object>>> assetsByUser = assetInfo.stream()
                .collect(Collectors.groupingBy(
                        row -> (String) row.get("email"), // Group by user email
                        Collectors.toList() // Collect all rows (assets) for each email
                ));

        // Step 4: Send personalized emails to each user
        for (Map.Entry<String, List<Map<String, Object>>> entry : assetsByUser.entrySet()) {
            String email = entry.getKey(); // User's email
            List<Map<String, Object>> userAssets = entry.getValue(); // Assets belonging to this user

            // Build the assets table
            StringBuilder assetsTable = new StringBuilder();
            for (Map<String, Object> asset : userAssets) {
                assetsTable.append("<tr>")
                        .append("<td>").append(getValueOrDefault(asset.get("category"))).append("</td>")
                        .append("<td>").append(getValueOrDefault(asset.get("code"))).append("</td>")
                        .append("<td>").append(getValueOrDefault(asset.get("serial"))).append("</td>")
                        .append("<td>").append(getValueOrDefault(asset.get("model"))).append("</td>")
                        .append("<td>").append(getValueOrDefault(asset.get("cpu"))).append("</td>")
                        .append("<td>").append(getValueOrDefault(asset.get("hdd"))).append("</td>")
                        .append("</tr>");
            }

            // Construct the final email body by appending the table rows
            String emailBody = """
                <!DOCTYPE html>
                <html>
                <head>
                    <style>
                        body {
                            font-family: Arial, sans-serif;
                            line-height: 1.6;
                            color: #333;
                            margin: 0;
                            padding: 0;
                        }
                        .container {
                            max-width: 600px;
                            margin: 20px auto;
                            padding: 20px;
                            border: 1px solid #ddd;
                            border-radius: 8px;
                            background-color: #f9f9f9;
                        }
                        h2 {
                            color: #007BFF;
                            text-align: center;
                        }
                        p {
                            margin-bottom: 20px;
                        }
                        table {
                            width: 100%%;
                            border-collapse: collapse;
                            margin-top: 10px;
                        }
                        th, td {
                            border: 1px solid #ddd;
                            padding: 10px;
                            text-align: left;
                        }
                        th {
                            background-color: #007BFF;
                            color: white;
                        }
                        tr:nth-child(even) {
                            background-color: #f2f2f2;
                        }
                        .footer {
                            margin-top: 20px;
                            font-size: 12px;
                            color: #777;
                            text-align: center;
                        }
                    </style>
                </head>
                <body>
                    <div class="container">
                        <h2>Asset Details</h2>
                        <p>Dear User,</p>
                        <p>Below are the details of your assets:</p>
                        <table>
                            <thead>
                                <tr>
                                    <th>Category</th>
                                    <th>Code</th>
                                    <th>Serial</th>
                                    <th>Model</th>
                                    <th>CPU</th>
                                    <th>HDD</th>
                                </tr>
                            </thead>
                            <tbody>
                                %s
                            </tbody>
                        </table>
                        <p>If you have any questions or need further assistance, please feel free to contact Administrator.</p>
                        <div class="footer">
                            <p>This is an automated email. Please do not reply directly to this message.</p>
                        </div>
                    </div>
                </body>
                </html>
            """.formatted(assetsTable.toString());

            // Log the final email body for debugging
//            System.out.println("Final Email Body for " + email + ": " + emailBody);

            // Step 5: Send the email
            String subject = mailTemplateEntity.getSubject();
            String from = mailTemplateEntity.getFromEmail(); // Replace with your sender email
            mailService.sendmail(from, subject, emailBody, email);
        }
        // Step 6: Update the last_asset_ack_sent column for all users
        userRepository.updateLastAssetAckSent(userIdArray);
    }

    // Helper method to handle null values
    private String getValueOrDefault(Object value) {
        return (value != null && !value.toString().trim().isEmpty()) ? value.toString() : "N/A";
    }


}
