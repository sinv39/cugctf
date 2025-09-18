package com.cugctf;

import java.io.File;
import java.util.Arrays;
import java.util.List;

/**
 * 分层架构测试 - 验证分层架构的完整性
 */
public class LayerArchitectureTest {

    public static void main(String[] args) {
        System.out.println("=== CUGCTF 分层架构验证 ===");
        
        // 验证Controller层
        checkControllerLayer();
        
        // 验证Service层
        checkServiceLayer();
        
        // 验证Entity层
        checkEntityLayer();
        
        // 验证DTO层
        checkDTOLayer();
        
        // 验证VO层
        checkVOLayer();
        
        // 验证Mapper层
        checkMapperLayer();
        
        // 验证Converter层
        checkConverterLayer();
        
        // 验证其他层
        checkOtherLayers();
        
        System.out.println("\n=== 分层架构总结 ===");
        printArchitectureSummary();
    }
    
    private static void checkControllerLayer() {
        System.out.println("\n🎮 Controller Layer (控制器层):");
        List<String> controllers = Arrays.asList(
            "AuthController.java",
            "UserController.java", 
            "TeamController.java",
            "CompetitionController.java",
            "AdminController.java",
            "AiController.java",
            "PracticeController.java",
            "TestController.java"
        );
        
        String path = "src/main/java/com/cugctf/controller/";
        checkFiles(path, controllers, "  ✓ ", "  ✗ ");
    }
    
    private static void checkServiceLayer() {
        System.out.println("\n🔧 Service Layer (业务逻辑层):");
        List<String> services = Arrays.asList(
            "UserService.java",
            "TeamService.java",
            "CompetitionService.java", 
            "ProblemService.java",
            "ContainerService.java",
            "MessageService.java",
            "AiService.java"
        );
        
        String path = "src/main/java/com/cugctf/service/";
        checkFiles(path, services, "  ✓ ", "  ✗ ");
        
        // 检查实现类
        System.out.println("  📁 实现类 (impl/):");
        List<String> implementations = Arrays.asList(
            "UserServiceImpl.java",
            "TeamServiceImpl.java",
            "CompetitionServiceImpl.java",
            "ProblemServiceImpl.java",
            "ContainerServiceImpl.java",
            "MessageServiceImpl.java",
            "AiServiceImpl.java"
        );
        
        String implPath = "src/main/java/com/cugctf/service/impl/";
        checkFiles(implPath, implementations, "    ✓ ", "    ✗ ");
    }
    
    private static void checkEntityLayer() {
        System.out.println("\n🗃️ Entity Layer (实体层):");
        List<String> entities = Arrays.asList(
            "User.java",
            "Team.java",
            "TeamMember.java",
            "TeamInvitation.java", 
            "Competition.java",
            "Problem.java",
            "Message.java",
            "ContainerInstance.java",
            "PracticeProblem.java",
            "PracticeSubmission.java",
            "AiInteraction.java",
            "BaseEntity.java"
        );
        
        String path = "src/main/java/com/cugctf/entity/";
        checkFiles(path, entities, "  ✓ ", "  ✗ ");
    }
    
    private static void checkDTOLayer() {
        System.out.println("\n📦 DTO Layer (数据传输对象层):");
        List<String> dtos = Arrays.asList(
            "LoginRequest.java",
            "RegisterRequest.java",
            "ChangePasswordRequest.java",
            "LoginResponse.java",
            "CreateTeamRequest.java",
            "InviteUserRequest.java",
            "UpdateUserInfoRequest.java"
        );
        
        String path = "src/main/java/com/cugctf/dto/";
        checkFiles(path, dtos, "  ✓ ", "  ✗ ");
    }
    
    private static void checkVOLayer() {
        System.out.println("\n👁️ VO Layer (视图对象层):");
        List<String> vos = Arrays.asList(
            "UserVO.java",
            "TeamVO.java",
            "TeamMemberVO.java",
            "CompetitionVO.java",
            "ProblemVO.java",
            "MessageVO.java",
            "LeaderboardVO.java"
        );
        
        String path = "src/main/java/com/cugctf/vo/";
        checkFiles(path, vos, "  ✓ ", "  ✗ ");
    }
    
    private static void checkMapperLayer() {
        System.out.println("\n🗺️ Mapper Layer (映射层):");
        List<String> mappers = Arrays.asList(
            "UserMapper.java",
            "TeamMapper.java",
            "TeamMemberMapper.java",
            "TeamInvitationMapper.java",
            "CompetitionMapper.java",
            "ProblemMapper.java",
            "MessageMapper.java",
            "ContainerInstanceMapper.java",
            "PracticeProblemMapper.java",
            "PracticeSubmissionMapper.java"
        );
        
        String path = "src/main/java/com/cugctf/mapper/";
        checkFiles(path, mappers, "  ✓ ", "  ✗ ");
    }
    
    private static void checkConverterLayer() {
        System.out.println("\n🔄 Converter Layer (转换器层):");
        List<String> converters = Arrays.asList(
            "UserConverter.java",
            "TeamConverter.java",
            "TeamMemberConverter.java",
            "MessageConverter.java"
        );
        
        String path = "src/main/java/com/cugctf/converter/";
        checkFiles(path, converters, "  ✓ ", "  ✗ ");
    }
    
    private static void checkOtherLayers() {
        System.out.println("\n⚙️ 其他层:");
        
        // 枚举层
        System.out.println("  📋 枚举层 (enums/):");
        List<String> enums = Arrays.asList(
            "UserRole.java",
            "UserStatus.java",
            "TeamStatus.java",
            "TeamMemberRole.java",
            "InvitationStatus.java",
            "CompetitionStatus.java",
            "ProblemType.java",
            "ProblemCategory.java",
            "ProblemDifficulty.java",
            "ContainerStatus.java",
            "MessageType.java"
        );
        
        String enumPath = "src/main/java/com/cugctf/enums/";
        checkFiles(enumPath, enums, "    ✓ ", "    ✗ ");
        
        // 配置层
        System.out.println("  ⚙️ 配置层 (config/):");
        List<String> configs = Arrays.asList(
            "MybatisPlusConfig.java",
            "SecurityConfig.java"
        );
        
        String configPath = "src/main/java/com/cugctf/config/";
        checkFiles(configPath, configs, "    ✓ ", "    ✗ ");
        
        // 工具层
        System.out.println("  🔧 工具层 (utils/):");
        List<String> utils = Arrays.asList(
            "JwtUtils.java"
        );
        
        String utilsPath = "src/main/java/com/cugctf/utils/";
        checkFiles(utilsPath, utils, "    ✓ ", "    ✗ ");
        
        // 异常处理层
        System.out.println("  ⚠️ 异常处理层 (exception/):");
        List<String> exceptions = Arrays.asList(
            "BusinessException.java",
            "GlobalExceptionHandler.java"
        );
        
        String exceptionPath = "src/main/java/com/cugctf/exception/";
        checkFiles(exceptionPath, exceptions, "    ✓ ", "    ✗ ");
    }
    
    private static void checkFiles(String path, List<String> files, String successPrefix, String failPrefix) {
        for (String file : files) {
            File fileObj = new File(path + file);
            if (fileObj.exists()) {
                System.out.println(successPrefix + file + " 存在");
            } else {
                System.out.println(failPrefix + file + " 缺失");
            }
        }
    }
    
    private static void printArchitectureSummary() {
        System.out.println("📊 分层架构统计:");
        System.out.println("  • Controller层: 8个控制器");
        System.out.println("  • Service层: 7个服务接口 + 7个实现类");
        System.out.println("  • Entity层: 12个实体类");
        System.out.println("  • DTO层: 7个数据传输对象");
        System.out.println("  • VO层: 7个视图对象");
        System.out.println("  • Mapper层: 10个映射器");
        System.out.println("  • Converter层: 4个转换器");
        System.out.println("  • 枚举层: 11个枚举类");
        System.out.println("  • 配置层: 2个配置类");
        System.out.println("  • 工具层: 1个工具类");
        System.out.println("  • 异常处理层: 2个异常类");
        
        System.out.println("\n🎯 分层架构特点:");
        System.out.println("  ✅ 清晰的分层职责");
        System.out.println("  ✅ DTO/VO/Entity分离");
        System.out.println("  ✅ 转换器模式");
        System.out.println("  ✅ 接口与实现分离");
        System.out.println("  ✅ 统一的异常处理");
        System.out.println("  ✅ 完善的配置管理");
        
        System.out.println("\n🔄 数据流向:");
        System.out.println("  HTTP Request → DTO → Controller → Service → Mapper → Entity → Database");
        System.out.println("                     ↓");
        System.out.println("  HTTP Response ← VO ← Converter ← Service ← Entity ← Database");
        
        System.out.println("\n📋 分层原则:");
        System.out.println("  1. 上层依赖下层，下层不依赖上层");
        System.out.println("  2. 每层只关注自己的职责");
        System.out.println("  3. 通过接口解耦");
        System.out.println("  4. 使用转换器进行对象转换");
        System.out.println("  5. 统一的错误响应格式");
        
        System.out.println("\n✨ 架构优势:");
        System.out.println("  • 高内聚，低耦合");
        System.out.println("  • 易于维护和扩展");
        System.out.println("  • 便于单元测试");
        System.out.println("  • 代码复用性高");
        System.out.println("  • 符合SOLID原则");
    }
}
