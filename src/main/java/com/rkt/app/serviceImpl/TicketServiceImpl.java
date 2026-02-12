package com.rkt.app.serviceImpl;

import com.rkt.app.dto.requestDto.ticket.TicketDto;
import com.rkt.app.entity.*;
import com.rkt.app.exception.GeneralException;
import com.rkt.app.exception.UserNotPresentException;
import com.rkt.app.mail.MailService;
import com.rkt.app.repository.*;
import com.rkt.app.security.CustomUserDetails;
import com.rkt.app.service.TicketService;
import jakarta.transaction.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.*;
import java.util.stream.Collectors;

import static java.lang.String.format;

//@Service
//public class TicketServiceImpl implements TicketService {
//
//    @Autowired
//    private TicketRepository ticketRepository;
//
//    @Autowired
//    private UserRepository userRepository;
//    @Autowired
//    private RoleRepository roleRepository;
//
//    @Autowired
//    private MailService mailService;
//
//    @Autowired
//    private MailTemplateRepository mailTemplateRepository;
//    @Autowired
//    private EmployeeRepository employeeRepository;
//
//    @Value("${backendIp}")
//    private String BASE_URL;
//
//    final private String rawBody = """
//                                <p><span style="font-family: Impact, Charcoal, sans-serif; font-size: 30px; color: rgb(74, 134, 232);">Asset Requirement Application</span></p><p><span style="font-family: Impact, Charcoal, sans-serif; font-size: 30px; color: rgb(74, 134, 232);"><br></span></p><table border = "1px" cellpadding="3px" style="border-collapse: collapse; width: 460px; height: 168px;"><tbody>
//                                <tr>
//                                	<td><strong>Ticket Id</strong></td>
//                                	<td>%s</td></tr>
//                                <tr>
//                                	<td style="width: 0.20vw;"><strong>Employee Code</strong></td>
//                                	<td style="width: 0.79vw;">%s</td></tr>
//                                <tr>
//                                	<td><strong>Employee Name</strong></td>
//                                	<td>%s</td></tr>
//                                <tr>
//                                	<td><strong>Application Date</strong></td>
//                                	<td>%s</td></tr>
//                                <tr>
//                                	<td><strong>Action Taken on</strong></td>
//                                	<td>%s</td></tr>
//                                <tr>
//                                	<td><strong>Demand for Asset</strong></td>
//                                	<td>%s</td></tr>
//                                <tr>
//                                	<td><strong>Status</strong></td>
//                                	<td>%s</td></tr>
//                                <tr>
//                                	<td><strong>Remark</strong></td>
//                                	<td>%s</td></tr></tbody></table><p><br></p>
//                                """;
//    final private String assetTicketPrefix= "RKT-AST-";
//
//    @Override
//    public void addNewTicket(List<String> category) {
//         String rawManagerMailBody = """
//    <p><span style="font-family: Impact, Charcoal, sans-serif; font-size: 30px; color: rgb(74, 134, 232);">Asset Requirement Application</span></p>
//    <p><span style="font-family: Impact, Charcoal, sans-serif; font-size: 30px; color: rgb(74, 134, 232);"><br></span></p>
//    <table border="1px" cellpadding="3px" style="border-collapse: collapse; width: 460px; height: 168px;">
//        <tbody>
//            <tr>
//                <td><strong>Ticket Id</strong></td>
//                <td>%s</td>
//            </tr>
//            <tr>
//                <td style="width: 0.20vw;"><strong>Employee Code</strong></td>
//                <td style="width: 0.79vw;">%s</td>
//            </tr>
//            <tr>
//                <td><strong>Employee Name</strong></td>
//                <td>%s</td>
//            </tr>
//            <tr>
//                <td><strong>Application Date</strong></td>
//                <td>%s</td>
//            </tr>
//            <tr>
//                <td><strong>Action Taken on</strong></td>
//                <td>%s</td>
//            </tr>
//            <tr>
//                <td><strong>Demand for Asset</strong></td>
//                <td>%s</td>
//            </tr>
//            <tr>
//                <td><strong>Status</strong></td>
//                <td>%s</td>
//            </tr>
//            <tr>
//                <td><strong>Remark</strong></td>
//                <td>%s</td>
//            </tr>
//        </tbody>
//    </table>
//    <p><br></p>
//    <p>Please take action:</p>
//     <p>
//         <a href="%s" style="background-color: green; color: white; padding: 10px 20px; text-decoration: none; border-radius: 5px; margin-right: 10px;">Approve</a>
//         <a href="%s" style="background-color: red; color: white; padding: 10px 20px; text-decoration: none; border-radius: 5px;">Reject</a>
//     </p>
//     <p><em>Note: These buttons will no longer work once an action has been taken.</em></p>
//""";
//        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
//        CustomUserDetails customUserDetails = (CustomUserDetails) authentication.getPrincipal();
//        long id = customUserDetails.getUserId();
//        UserEntity userEntity = userRepository.findById(id).orElseThrow(() -> new UserNotPresentException("User does not exist"));
//        EmployeeEntity employeeEntity = employeeRepository.findByUserEntity_Id(id);
//        UserEntity manager = userRepository.findById(userEntity.getManager()).orElseThrow(() -> new UserNotPresentException("Manager not found"));
//
//        List<String> listOfRoles = userEntity.getSetOfRoles().stream()
//                .map(RolesEntity::getRole)
//                .collect(Collectors.toList());
//
//        for (String req : category) {
//            if (ticketRepository.existsByUserEntity_IdAndCategoryIgnoreCaseAndState(id, req, 1)) {
//                throw new GeneralException("Ticket request already exists");
//            } else {
//                TicketEntity ticketEntity = TicketEntity.builder()
//                        .category(req)
//                        .ticketRaisedOn(LocalDate.now())
//                        .Status("Waiting for approval by manager")
//                        .userEntity(userEntity)
//                        .code(200)
//                        .state(1)
//                        .actionToken(UUID.randomUUID().toString())
//                        .build();
//
//                if (listOfRoles.contains("MANAGER") || listOfRoles.contains("ADMINISTRATOR") || listOfRoles.contains("DIRECTOR") || listOfRoles.contains("ASSET-MANAGER")) {
//                    ticketEntity.setCode(300);
//                }
//
//                MailTemplateEntity mailTemplateEntity = mailTemplateRepository.findByCode(1)
//                        .orElseThrow(() -> new GeneralException("Mail Template not found"));
//
//                String from = mailTemplateEntity.getFromEmail();
//                String subject = mailTemplateEntity.getSubject();
//
//                TicketEntity ticket = ticketRepository.save(ticketEntity);
//
//                // Generate Approve and Reject links
//                String approveLink = BASE_URL+"/ticket/action?ticketId=" + ticket.getId() + "&action=approve&token=" + ticket.getActionToken();
//                String rejectLink = BASE_URL+"/ticket/action?ticketId=" + ticket.getId() + "&action=reject&token=" + ticket.getActionToken();
//
//                String text = format(rawManagerMailBody,
//                        assetTicketPrefix + ticket.getId(),
//                        employeeEntity.getEmpId(),
//                        userEntity.getName(),
//                        ticketEntity.getTicketRaisedOn().format(DateTimeFormatter.ofPattern("dd-MM-yyyy")),
//                        LocalDate.now().format(DateTimeFormatter.ofPattern("dd-MM-yyyy")),
//                        req,
//                        "Waiting for approval by manager",
//                        "None",
//                        approveLink, // Pass the Approve link
//                        rejectLink  // Pass the Reject link
//                );
//
//                String to = manager.getEmail();
////                String to = "piyush.koley@kirtitec.com"; // Replace with manager.getEmail()
//                mailService.sendmail(from, subject, text, to);
//
//            }
//        }
//    }
//
//    @Override
//    public List<?> getTicketByRole() {
//
//        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
//        CustomUserDetails customUserDetails= (CustomUserDetails) authentication.getPrincipal();
//
//        long id =  customUserDetails.getUserId();
//        UserEntity userEntity = userRepository.findById(id).orElseThrow(()-> new UserNotPresentException("User is not exists"));
//
//        Set<RolesEntity> setOfRolesEntity = userEntity.getSetOfRoles();
//        Set<String> setOfRoles= setOfRolesEntity.stream()
//                .map(RolesEntity::getRole)
//                .collect(Collectors.toSet());
//
//        List<TicketDto> ticketDtoList = new ArrayList<>();
//        if (setOfRoles.contains("MANAGER")) {
//            List<TicketEntity> ticketEntities = ticketRepository.findALlByManagerId(id);
//
//            for (TicketEntity entity : ticketEntities) {
//
//                TicketDto ticketDto = TicketDto
//                        .builder()
//                        .id(entity.getId())
//                        .ticketId(assetTicketPrefix+entity.getId())
//                        .ticketRaisedOn(entity.getTicketRaisedOn())
//                        .category(entity.getCategory())
//                        .code(entity.getCode())
//                        .status(entity.getStatus())
//                        .state(entity.getState())
//                        .userId(entity.getUserEntity().getId())
//                        .userName(entity.getUserEntity().getName())
//                        .token(entity.getActionToken())
//                        .build();
//
//                ticketDtoList.add(ticketDto);
//            }
//        }
//        else if (setOfRoles.contains("ADMINISTRATOR")||setOfRoles.contains("ASSET-MANAGER")) {
//
//            List<TicketEntity> ticketEntities = ticketRepository.findAllForAdministrator();
//            for (TicketEntity entity : ticketEntities) {
//
//                TicketDto ticketDto = TicketDto
//                        .builder()
//                        .id(entity.getId())
//                        .ticketId(assetTicketPrefix+entity.getId())
//                        .ticketRaisedOn(entity.getTicketRaisedOn())
//                        .category(entity.getCategory())
//                        .code(entity.getCode())
//                        .status(entity.getStatus())
//                        .state(entity.getState())
//                        .userId(entity.getUserEntity().getId())
//                        .userName(entity.getUserEntity().getName())
//                        .token(entity.getActionToken())
//                        .build();
//
//                ticketDtoList.add(ticketDto);
//            }
//        }
//        else {
//            List<TicketEntity> listOfTicketEntity = ticketRepository.findByUser(id);
//
//            for (TicketEntity entity : listOfTicketEntity){
//                TicketDto ticketDto = TicketDto
//                        .builder()
//                        .id(entity.getId())
//                        .ticketId(assetTicketPrefix+entity.getId())
//                        .ticketRaisedOn(entity.getTicketRaisedOn())
//                        .category(entity.getCategory())
//                        .code(entity.getCode())
//                        .status(entity.getStatus())
//                        .state(entity.getState())
//                        .userId(entity.getUserEntity().getId())
//                        .userName(entity.getUserEntity().getName())
//                        .token(entity.getActionToken())
//                        .build();
//
//                ticketDtoList.add(ticketDto);
//            }
//        }
//        return ticketDtoList;
//    }
//
//    @Override
//    public void updateTicket(TicketDto ticketDto) {
//        String remark = ticketDto.getRemark();
//        long ticketId = ticketDto.getId();
//        String ticketId2 = assetTicketPrefix+ticketId;
//
//        TicketEntity ticketEntity = ticketRepository.findById(ticketId)
//                .orElseThrow(()-> new UserNotPresentException("Ticket doesn't exist"));
//
//        ticketEntity.setRemark(remark);
//
//        UserEntity userEntity=ticketEntity.getUserEntity();
//        UserEntity manager= userRepository.findById(userEntity.getManager()).orElseThrow(()-> new UserNotPresentException("Manager not found"));
//        EmployeeEntity employeeEntity = employeeRepository.findByUserEntity_Id(userEntity.getId());
//
//        long code = ticketDto.getCode();
//
//        MailTemplateEntity mailTemplateEntity = mailTemplateRepository.findByCode(1)
//                .orElseThrow(()-> new GeneralException("Mail Template not found"));
//
//
//        String from = mailTemplateEntity.getFromEmail();
//        String subject=mailTemplateEntity.getSubject();
//
//
//        if (code==100){
//            ticketEntity.setCode(code);
//            ticketEntity.setStatus("REJECTED");
//            ticketEntity.setState(-1);
//
//            String text= format(rawBody,
//                    ticketId2,
//                    employeeEntity.getEmpId(),
//                    userEntity.getName(),
//                    ticketEntity.getTicketRaisedOn().format(DateTimeFormatter.ofPattern("dd-MM-yyyy")),
//                    LocalDate.now().format(DateTimeFormatter.ofPattern("dd-MM-yyyy")),
//                    ticketEntity.getCategory(),
//                    """
//                    <span style="color: red;"><b>REJECTED</b></span>
//                    """,
//                    remark
//            );
//
//            System.out.println("after **************");
//            String to=userEntity.getEmail();
////            String to="anurag.chauhan@kirtitec.com";
////            String cc=mailTemplateEntity.getCc();
//            mailService.sendmail(from,subject,text,to);
//        }
//        /**
//         * This executes when manager approve
//         */
//        else if (code==300) {
//            ticketEntity.setCode(code);
//            ticketEntity.setStatus("Pending for Allocation");
//            ticketEntity.setState(1);
//
//            // send mail to user and asset manager....
//            String[] listOfAssetManager = userRepository.findAssetManagerMailList();
//
//            String text= format(rawBody,
//                    ticketId2,
//                    employeeEntity.getEmpId(),
//                    userEntity.getName(),
//                    ticketEntity.getTicketRaisedOn().format(DateTimeFormatter.ofPattern("dd-MM-yyyy")),
//                    LocalDate.now().format(DateTimeFormatter.ofPattern("dd-MM-yyyy")),
//                    ticketEntity.getCategory(),
//                    """
//                    <span style="color: blue;"><b>Pending for Allocation</b></span>
//                    """,
//                    remark
//            );
//
//
//            String to=userEntity.getEmail();
////            String to="anurag.chauhan@kirtitec.com";
//            mailService.sendmail(from,subject,text,to);
//            mailService.sendmail(from,subject,text,listOfAssetManager);
//
//
//        } else if (code==400) {
//            ticketEntity.setCode(code);
//            ticketEntity.setStatus("Allocated");
//            ticketEntity.setState(0);
//
//            String text= format(rawBody,
//                    ticketId2,
//                    employeeEntity.getEmpId(),
//                    userEntity.getName(),
//                    ticketEntity.getTicketRaisedOn().format(DateTimeFormatter.ofPattern("dd-MM-yyyy")),
//                    LocalDate.now().format(DateTimeFormatter.ofPattern("dd-MM-yyyy")),
//                    ticketEntity.getCategory(),
//                    """
//                    <span style="color: green;"><b>Allocated</b></span>
//                    """,
//                    ticketEntity.getRemark()
//            );
//
//            String[] to = {manager.getEmail(),userEntity.getEmail()};
////            String to="anurag.chauhan@kirtitec.com";
////            String cc=mailTemplateEntity.getCc();
//            mailService.sendmail(from,subject,text,to);
//        }
//        ticketEntity.setRemark(ticketDto.getRemark());
//        ticketRepository.save(ticketEntity);
//
//    }
//
//    @Override
//    public Set<?> getMyTicket() {
//        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
//        CustomUserDetails customUserDetails= (CustomUserDetails) authentication.getPrincipal();
//
//        long id =  customUserDetails.getUserId();
//        UserEntity userEntity = userRepository.findById(id).orElseThrow(()-> new UserNotPresentException("User is not exists"));
//        Set<TicketEntity> setOfTicket = userEntity.getSetOfTicket();
//        return setOfTicket;
//    }
//
//    @Transactional
//    @Override
//    public void processTicketAction(long ticketId, String action, String token) {
//        // Fetch the ticket by ID
//        TicketEntity ticketEntity = ticketRepository.findById(ticketId)
//                .orElseThrow(() -> new GeneralException("Ticket not found"));
//
//        // Validate the token
//        if (!token.equals(ticketEntity.getActionToken())) {
//            throw new GeneralException("Invalid token.");
//        }
//
//        // Update ticket status based on the action
//        if ("approve".equalsIgnoreCase(action)) {
//            ticketEntity.setCode(300); // Assuming 300 represents approval
//            ticketEntity.setStatus("Pending for Allocation");
//            ticketEntity.setState(1);
//        } else if ("reject".equalsIgnoreCase(action)) {
//            ticketEntity.setCode(100); // Assuming 100 represents rejection
//            ticketEntity.setStatus("REJECTED");
//            ticketEntity.setState(-1);
//        } else {
//            throw new GeneralException("Invalid action.");
//        }
//
//        // Clear the token after processing the action
//        ticketEntity.setActionToken(null);
//
//        // Save the updated ticket
//        ticketRepository.save(ticketEntity);
//    }
//
//    @Transactional
//    @Override
//    public void rejectOldTicket() {
//
//        String template = """
//                <!DOCTYPE html>
//                <html>
//                <head>
//                  <style>
//                    .email-container {
//                      font-family: 'Segoe UI', Tahoma, Geneva, Verdana, sans-serif;
//                      max-width: 600px;
//                      margin: auto;
//                      padding: 20px;
//                      border: 1px solid #ddd;
//                      border-radius: 6px;
//                      background-color: #ffffff;
//                      color: #333333;
//                    }
//                    .email-header {
//                      font-size: 18px;
//                      font-weight: 600;
//                      color: #d32f2f;
//                      margin-bottom: 16px;
//                    }
//                    .email-body {
//                      font-size: 15px;
//                      line-height: 1.6;
//                      margin-bottom: 20px;
//                    }
//                    .ticket-details {
//                      background-color: #f4f4f4;
//                      border-left: 4px solid #1976d2;
//                      padding: 12px;
//                      font-family: Consolas, monospace;
//                      margin-bottom: 20px;
//                    }
//                    .email-footer {
//                      font-size: 13px;
//                      color: #666666;
//                      border-top: 1px solid #dddddd;
//                      padding-top: 10px;
//                      margin-top: 20px;
//                    }
//                    .note {
//                      font-size: 13px;
//                      color: #999999;
//                      font-style: italic;
//                      margin-top: 10px;
//                    }
//                  </style>
//                </head>
//                <body>
//                  <div class="email-container">
//                    <div class="email-header">Notice of Ticket Rejection</div>
//                    <div class="email-body">
//                      Dear User,<br><br>
//                      We would like to inform you that your asset ticket has been automatically <strong>marked as rejected</strong> due to not approved for over 10 days.
//                    </div>
//                    <div class="ticket-details">
//                      Ticket Reference: <strong>RKT-AST-{{TID}}</strong><br>
//                      Ticket Category: <strong>{{CATEGORY}}</strong>
//                    </div>
//                    <div class="email-body">
//                      If you still require assistance, please log in to the support portal and raise a new ticket at your convenience.
//                    </div>
//                    <div class="email-footer">
//                      Regards,<br>
//                      IT Helpdesk Team
//                      <div class="note">
//                        Please do not reply to this email. This is a system-generated message and replies will not be monitored.
//                      </div>
//                    </div>
//                  </div>
//                </body>
//                </html>
//                """;
//        List<Map<?,?>> ticketsToReject = ticketRepository.getTicketToReject();
//
//        for (Map<?, ?> row : ticketsToReject) {
//            Long tid = ((Number) row.get("tid")).longValue();
//            String email = (String) row.get("email");
//            String category = (String) row.get("category");
//
//            String htmlBody = template
//                    .replace("{{TID}}", String.valueOf(tid))
//                    .replace("{{CATEGORY}}", category);
//
//            String ticketCode = "RKT-AST-" + tid;
//            String subject = "Ticket Rejected: " + ticketCode;
//            String from = "asset";
//            mailService.sendmail(from,subject,htmlBody,email);
//        }
//        ticketRepository.rejectOldTickets();
//    }
//
//    @Override
//    public void deleteMyTicket(long ticketId) {
//        // Get the currently authenticated user
//        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
//        CustomUserDetails customUserDetails = (CustomUserDetails) authentication.getPrincipal();
//        long userId = customUserDetails.getUserId();
//
//        // Find the ticket by ID
//        TicketEntity ticketEntity = ticketRepository.findById(ticketId)
//                .orElseThrow(() -> new GeneralException("Ticket not found"));
//
//        // Check if the logged-in user owns this ticket
//        if (ticketEntity.getUserEntity() == null || ticketEntity.getUserEntity().getId() != userId) {
//            throw new GeneralException("You are not authorized to delete this ticket.");
//        }
//
//        // Mark the ticket as rejected (soft delete)
//        ticketEntity.setState(-1);  // -1 means rejected/deleted
//        ticketEntity.setCode(100);
//        ticketEntity.setStatus("REJECTED");
//        ticketRepository.save(ticketEntity);
//    }
//
//}
@Service
public class TicketServiceImpl implements TicketService {

    @Autowired
    private TicketRepository ticketRepository;

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private MailService mailService;

    @Autowired
    private MailTemplateRepository mailTemplateRepository;

    @Autowired
    private EmployeeRepository employeeRepository;

    @Value("${backendIp}")
    private String BASE_URL;

    final private String rawBody = """
                                <p><span style="font-family: Impact, Charcoal, sans-serif; font-size: 30px; color: rgb(74, 134, 232);">Asset Requirement Application</span></p><p><span style="font-family: Impact, Charcoal, sans-serif; font-size: 30px; color: rgb(74, 134, 232);"><br></span></p><table border = "1px" cellpadding="3px" style="border-collapse: collapse; width: 460px; height: 168px;"><tbody>
                                <tr>
                                    <td><strong>Ticket Id</strong></td>
                                    <td>%s</td></tr>
                                <tr>
                                    <td style="width: 0.20vw;"><strong>Employee Code</strong></td>
                                    <td style="width: 0.79vw;">%s</td></tr>
                                <tr>
                                    <td><strong>Employee Name</strong></td>
                                    <td>%s</td></tr>
                                <tr>
                                    <td><strong>Application Date</strong></td>
                                    <td>%s</td></tr>
                                <tr>
                                    <td><strong>Action Taken on</strong></td>
                                    <td>%s</td></tr>
                                <tr>
                                    <td><strong>Demand for Asset</strong></td>
                                    <td>%s</td></tr>
                                <tr>
                                    <td><strong>Status</strong></td>
                                    <td>%s</td></tr>
                                <tr>
                                    <td><strong>Remark</strong></td>
                                    <td>%s</td></tr></tbody></table><p><br></p>
                                """;

    private static final String ASSET_TICKET_PREFIX = "RKT-AST-";

    private static final DateTimeFormatter DATE_FORMATTER = DateTimeFormatter.ofPattern("dd-MM-yyyy");

    @Override
    public void addNewTicket(List<String> categories) {
        CustomUserDetails userDetails = getCurrentUserDetails();
        UserEntity user = fetchUser(userDetails.getUserId());
        EmployeeEntity employee = employeeRepository.findByUserEntity_Id(user.getId());
        UserEntity manager = fetchUser(user.getManager());

        List<String> userRoles = getUserRoles(user);

        for (String category : categories) {
            validateDuplicateTicket(user.getId(), category);

            TicketEntity ticket = buildNewTicket(user, category, userRoles);
            MailTemplateEntity template = fetchMailTemplate(1);

            TicketEntity savedTicket = ticketRepository.save(ticket);

            sendTicketForApprovalEmail(savedTicket, employee, user, manager, template);
        }
    }

    @Override
    public List<TicketDto> getTicketByRole() {
        CustomUserDetails userDetails = getCurrentUserDetails();
        long userId = userDetails.getUserId();

        UserEntity user = fetchUser(userId);
        Set<String> roles = getUserRolesSet(user);

        List<TicketEntity> tickets = roles.contains("MANAGER") ? ticketRepository.findALlByManagerId(userId)
                : roles.stream().anyMatch(role -> role.equals("ADMINISTRATOR") || role.equals("ASSET-MANAGER"))
                ? ticketRepository.findAllForAdministrator()
                : ticketRepository.findByUser(userId);

        return tickets.stream().map(this::toTicketDto).collect(Collectors.toList());
    }

    @Override
    public void updateTicket(TicketDto ticketDto) {
        TicketEntity ticket = fetchTicket(ticketDto.getId());

        ticket.setRemark(ticketDto.getRemark());

        UserEntity ticketOwner = ticket.getUserEntity();
        UserEntity manager = fetchUser(ticketOwner.getManager());
        EmployeeEntity employee = employeeRepository.findByUserEntity_Id(ticketOwner.getId());
        MailTemplateEntity mailTemplate = fetchMailTemplate(1);

        switch ((int) ticketDto.getCode()) {
            case 100 -> handleRejectedTicket(ticket, ticketDto.getRemark(), ticketOwner, mailTemplate, employee);
            case 300 -> handleApprovedTicket(ticket, ticketDto.getRemark(), ticketOwner, mailTemplate, employee);
            case 400 -> handleAllocatedTicket(ticket, ticketDto.getRemark(), ticketOwner, mailTemplate, employee, manager);
            default -> throw new GeneralException("Unsupported ticket code");
        }
        ticketRepository.save(ticket);
    }

    @Override
    public Set<TicketEntity> getMyTicket() {
        CustomUserDetails userDetails = getCurrentUserDetails();
        UserEntity user = fetchUser(userDetails.getUserId());
        return user.getSetOfTicket();
    }

    @Transactional
    @Override
    public void processTicketAction(long ticketId, String action, String token) {
        TicketEntity ticket = fetchTicket(ticketId);

        if (!token.equals(ticket.getActionToken())) {
            throw new GeneralException("Invalid token.");
        }

        if ("approve".equalsIgnoreCase(action)) {
            ticket.setCode(300);
            ticket.setStatus("Pending for Allocation");
            ticket.setState(1);
        } else if ("reject".equalsIgnoreCase(action)) {
            ticket.setCode(100);
            ticket.setStatus("REJECTED");
            ticket.setState(-1);
        } else {
            throw new GeneralException("Invalid action.");
        }

        ticket.setActionToken(null);
        ticketRepository.save(ticket);
    }

    @Transactional
    @Override
    public void rejectOldTicket() {
        final String template = """
                <!DOCTYPE html>
                <html>
                <head>
                  <style>
                    .email-container {
                      font-family: 'Segoe UI', Tahoma, Geneva, Verdana, sans-serif;
                      max-width: 600px;
                      margin: auto;
                      padding: 20px;
                      border: 1px solid #ddd;
                      border-radius: 6px;
                      background-color: #ffffff;
                      color: #333333;
                    }
                    .email-header {
                      font-size: 18px;
                      font-weight: 600;
                      color: #d32f2f;
                      margin-bottom: 16px;
                    }
                    .email-body {
                      font-size: 15px;
                      line-height: 1.6;
                      margin-bottom: 20px;
                    }
                    .ticket-details {
                      background-color: #f4f4f4;
                      border-left: 4px solid #1976d2;
                      padding: 12px;
                      font-family: Consolas, monospace;
                      margin-bottom: 20px;
                    }
                    .email-footer {
                      font-size: 13px;
                      color: #666666;
                      border-top: 1px solid #dddddd;
                      padding-top: 10px;
                      margin-top: 20px;
                    }
                    .note {
                      font-size: 13px;
                      color: #999999;
                      font-style: italic;
                      margin-top: 10px;
                    }
                  </style>
                </head>
                <body>
                  <div class="email-container">
                    <div class="email-header">Notice of Ticket Rejection</div>
                    <div class="email-body">
                      Dear User,<br><br>
                      We would like to inform you that your asset ticket has been automatically <strong>marked as rejected</strong> due to not approved for over 10 days.
                    </div>
                    <div class="ticket-details">
                      Ticket Reference: <strong>RKT-AST-{{TID}}</strong><br>
                      Ticket Category: <strong>{{CATEGORY}}</strong>
                    </div>
                    <div class="email-body">
                      If you still require assistance, please log in to the support portal and raise a new ticket at your convenience.
                    </div>
                    <div class="email-footer">
                      Regards,<br>
                      IT Helpdesk Team
                      <div class="note">
                        Please do not reply to this email. This is a system-generated message and replies will not be monitored.
                      </div>
                    </div>
                  </div>
                </body>
                </html>
                """;

        List<Map<?, ?>> ticketsToReject = ticketRepository.getTicketToReject();

        for (Map<?, ?> row : ticketsToReject) {
            Long tid = ((Number) row.get("tid")).longValue();
            String email = (String) row.get("email");
            String category = (String) row.get("category");

            String htmlBody = template.replace("{{TID}}", String.valueOf(tid))
                    .replace("{{CATEGORY}}", category);

            String ticketCode = ASSET_TICKET_PREFIX + tid;
            String subject = "Ticket Rejected: " + ticketCode;
            mailService.sendmail("asset", subject, htmlBody, email);
        }
        ticketRepository.rejectOldTickets();
    }

    @Override
    public void deleteMyTicket(long ticketId) {
        CustomUserDetails userDetails = getCurrentUserDetails();
        TicketEntity ticket = fetchTicket(ticketId);

        if (ticket.getUserEntity() == null || ticket.getUserEntity().getId() != userDetails.getUserId()) {
            throw new GeneralException("You are not authorized to delete this ticket.");
        }

        ticket.setState(-1);
        ticket.setCode(100);
        ticket.setStatus("REJECTED");
        ticketRepository.save(ticket);
    }

    /* --- Helper Methods --- */

    private String buildTicketEmailBody(
            String ticketId,
            String employeeCode,
            String employeeName,
            String applicationDate,
            String actionTakenOn,
            String demandForAsset,
            String status,
            String remark) {
        return String.format(rawBody,
                ticketId,
                employeeCode,
                employeeName,
                applicationDate,
                actionTakenOn,
                demandForAsset,
                status,
                remark);
    }

    private CustomUserDetails getCurrentUserDetails() {
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        return (CustomUserDetails) authentication.getPrincipal();
    }

    private UserEntity fetchUser(Long userId) {
        return userRepository.findById(userId).orElseThrow(() -> new UserNotPresentException("User not found"));
    }

    private TicketEntity fetchTicket(Long ticketId) {
        return ticketRepository.findById(ticketId).orElseThrow(() -> new GeneralException("Ticket not found"));
    }

    private List<String> getUserRoles(UserEntity user) {
        return user.getSetOfRoles().stream()
                .map(RolesEntity::getRole)
                .collect(Collectors.toList());
    }

    private Set<String> getUserRolesSet(UserEntity user) {
        return user.getSetOfRoles().stream()
                .map(RolesEntity::getRole)
                .collect(Collectors.toSet());
    }

    private void validateDuplicateTicket(long userId, String category) {
        if (ticketRepository.existsByUserEntity_IdAndCategoryIgnoreCaseAndState(userId, category, 1)) {
            throw new GeneralException("Ticket request already exists");
        }
    }

    private TicketEntity buildNewTicket(UserEntity user, String category, List<String> roles) {
        long code = (roles.stream().anyMatch(r -> List.of("MANAGER", "ADMINISTRATOR", "DIRECTOR", "ASSET-MANAGER").contains(r))) ? 300 : 200;

        return TicketEntity.builder()
                .category(category)
                .ticketRaisedOn(LocalDate.now())
                .Status("Waiting for approval by manager")
                .userEntity(user)
                .code(code)
                .state(1)
                .actionToken(UUID.randomUUID().toString())
                .build();
    }

    private void sendTicketForApprovalEmail(TicketEntity ticket, EmployeeEntity employee, UserEntity user, UserEntity manager, MailTemplateEntity template) {
        String approveLink = BASE_URL + "/ticket/action?ticketId=" + ticket.getId() + "&action=approve&token=" + ticket.getActionToken();
        String rejectLink = BASE_URL + "/ticket/action?ticketId=" + ticket.getId() + "&action=reject&token=" + ticket.getActionToken();

        String emailContent = String.format(
                """
                <p><span style="font-family: Impact, Charcoal, sans-serif; font-size: 30px; color: rgb(74, 134, 232);">Asset Requirement Application</span></p>
                <p><span style="font-family: Impact, Charcoal, sans-serif; font-size: 30px; color: rgb(74, 134, 232);"><br></span></p>
                <table border="1px" cellpadding="3px" style="border-collapse: collapse; width: 460px; height: 168px;">
                    <tbody>
                        <tr><td><strong>Ticket Id</strong></td><td>%s</td></tr>
                        <tr><td style="width: 0.20vw;"><strong>Employee Code</strong></td><td style="width: 0.79vw;">%s</td></tr>
                        <tr><td><strong>Employee Name</strong></td><td>%s</td></tr>
                        <tr><td><strong>Application Date</strong></td><td>%s</td></tr>
                        <tr><td><strong>Action Taken on</strong></td><td>%s</td></tr>
                        <tr><td><strong>Demand for Asset</strong></td><td>%s</td></tr>
                        <tr><td><strong>Status</strong></td><td>%s</td></tr>
                        <tr><td><strong>Remark</strong></td><td>%s</td></tr>
                    </tbody>
                </table>
                <p>Please take action:</p>
                <p>
                    <a href="%s" style="background-color: green; color: white; padding: 10px 20px; text-decoration: none; border-radius: 5px; margin-right: 10px;">Approve</a>
                    <a href="%s" style="background-color: red; color: white; padding: 10px 20px; text-decoration: none; border-radius: 5px;">Reject</a>
                </p>
                <p><em>Note: These buttons will no longer work once an action has been taken.</em></p>
                """,
                ASSET_TICKET_PREFIX + ticket.getId(),
                employee.getEmpId(),
                user.getName(),
                ticket.getTicketRaisedOn().format(DATE_FORMATTER),
                LocalDate.now().format(DATE_FORMATTER),
                ticket.getCategory(),
                ticket.getStatus(),
                "None",
                approveLink,
                rejectLink
        );

        mailService.sendmail(template.getFromEmail(), template.getSubject(), emailContent, manager.getEmail());
    }

    private TicketDto toTicketDto(TicketEntity entity) {
        return TicketDto.builder()
                .id(entity.getId())
                .ticketId(ASSET_TICKET_PREFIX + entity.getId())
                .ticketRaisedOn(entity.getTicketRaisedOn())
                .category(entity.getCategory())
                .code(entity.getCode())
                .status(entity.getStatus())
                .state(entity.getState())
                .userId(entity.getUserEntity().getId())
                .userName(entity.getUserEntity().getName())
                .token(entity.getActionToken())
                .build();
    }

    private MailTemplateEntity fetchMailTemplate(int code) {
        return mailTemplateRepository.findByCode(code)
                .orElseThrow(() -> new GeneralException("Mail Template not found"));
    }

    private void handleRejectedTicket(TicketEntity ticket, String remark, UserEntity user, MailTemplateEntity template, EmployeeEntity employee) {
        ticket.setCode(100);
        ticket.setStatus("REJECTED");
        ticket.setState(-1);

        String employeeCode = employee.getEmpId() != 0 ? String.valueOf(employee.getEmpId()) : "N/A";

        String content = buildTicketEmailBody(
                ASSET_TICKET_PREFIX + ticket.getId(),
                employeeCode,
                user.getName(),
                ticket.getTicketRaisedOn().format(DATE_FORMATTER),
                LocalDate.now().format(DATE_FORMATTER),
                ticket.getCategory(),
                "<span style=\"color: red;\"><b>REJECTED</b></span>",
                remark
        );
        mailService.sendmail(template.getFromEmail(), template.getSubject(), content, user.getEmail());
    }

    private void handleApprovedTicket(TicketEntity ticket, String remark, UserEntity user, MailTemplateEntity template, EmployeeEntity employee) {
        ticket.setCode(300);
        ticket.setStatus("Pending for Allocation");
        ticket.setState(1);

        String employeeCode = employee.getEmpId() != 0 ? String.valueOf(employee.getEmpId()) : "N/A";

        String content = buildTicketEmailBody(
                ASSET_TICKET_PREFIX + ticket.getId(),
                employeeCode,
                user.getName(),
                ticket.getTicketRaisedOn().format(DATE_FORMATTER),
                LocalDate.now().format(DATE_FORMATTER),
                ticket.getCategory(),
                "<span style=\"color: blue;\"><b>Pending for Allocation</b></span>",
                remark
        );
        mailService.sendmail(template.getFromEmail(), template.getSubject(), content, user.getEmail());

        String[] assetManagers = userRepository.findAssetManagerMailList();
        mailService.sendmail(template.getFromEmail(), template.getSubject(), content, assetManagers);
    }

    private void handleAllocatedTicket(TicketEntity ticket, String remark, UserEntity user, MailTemplateEntity template, EmployeeEntity employee, UserEntity manager) {
        ticket.setCode(400);
        ticket.setStatus("Allocated");
        ticket.setState(0);

        String employeeCode = employee.getEmpId() != 0 ? String.valueOf(employee.getEmpId()) : "N/A";

        String content = buildTicketEmailBody(
                ASSET_TICKET_PREFIX + ticket.getId(),
                employeeCode,
                user.getName(),
                ticket.getTicketRaisedOn().format(DATE_FORMATTER),
                LocalDate.now().format(DATE_FORMATTER),
                ticket.getCategory(),
                "<span style=\"color: green;\"><b>Allocated</b></span>",
                remark
        );
        String[] recipients = {manager.getEmail(), user.getEmail()};
        mailService.sendmail(template.getFromEmail(), template.getSubject(), content, recipients);
    }

}

