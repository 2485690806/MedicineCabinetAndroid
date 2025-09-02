package leesche.smartrecycling.base.common;

import android.os.Environment;

import java.io.File;
import java.util.ArrayList;
import java.util.List;

public class Constants {
    /**
     * 调试开关
     */
    public static boolean isPowerOn = false;
    public static boolean IS_TEST = true; //是否测试环境
    public static boolean DEVICE_STATUS = true;
    public static boolean isSGServer = true;
    public static boolean IS_OTHER_PLATFORM = false;//第三方接口
    public static String VERSION_UPDATE_URL = "https://youyicloud-app.oss-cn-shanghai.aliyuncs.com/new_smart_recycling/update.json";
    public static String FIRMWARE_VERSION_UPDATE_URL = "https://youyicloud-app.oss-cn-shanghai.aliyuncs.com/new_smart_recycling/update_firmware.json";
    public static String EVALUATION_URL = "https://youyicloud-app.oss-cn-shanghai.aliyuncs.com/app_config/";
    public static String UPDATE_TYPE = "";

    /**
     * 缓存文件夹
     */
    public static final String SDCARD_DIR = Environment.getExternalStorageDirectory().getAbsolutePath();
    public static final String BASE_CACHE_DIR = SDCARD_DIR + "/RVM";
    public static final String BASE_APP_UPDATE = SDCARD_DIR + "/AutoInstaller";
    public static String AISLE_LOCK_STYLES = BASE_CACHE_DIR + "/aisleConfig.txt";
    public static String LOGGER = BASE_CACHE_DIR + "/logger";
    public static String LAYER_LIST = BASE_CACHE_DIR + "/layer_list.txt";
    public static String LAYER_VALUE = BASE_CACHE_DIR + "/layer_value.txt";
    public static String WELCOME_AUDIO_OGG = BASE_CACHE_DIR + "/welocome.OGG";
    public static String LOGIN_AUDIO_OGG = BASE_CACHE_DIR + "/login.OGG";
    public static final String VIDEO_CACHE_DIR = BASE_CACHE_DIR + "/Video";
    public static final String DEFAULT_VIDEO_CACHE_DIR = VIDEO_CACHE_DIR + "/default";
    public static final String LOG_CACHE_DIR = BASE_CACHE_DIR + "/log";
    public static final String ACFACE_DIR = BASE_CACHE_DIR + "/acface";
    public static String DEFAULT_TEST_URL = VIDEO_CACHE_DIR + "/default.mp4";
    public static final String APK_CACHE_DIR = BASE_CACHE_DIR + "/apk";
    public static final String PHOTO_DIR = BASE_CACHE_DIR + "/img";
    public static final String AD_IMAGE_DIR = BASE_CACHE_DIR + "/ad_img";
    public static final String POC_CAMERA_SNAPSHOT_DIR = BASE_CACHE_DIR + "/snapshot";
    public static final String POC_CAMERA_DIR = BASE_CACHE_DIR + "/poc_video";
    public static final String FFMPEG_RECORD_VIDEO = Constants.POC_CAMERA_DIR + "/FFMPEG";
    public static final String UPDATE_CONFIG = BASE_CACHE_DIR + "/update.json";
    public static final String BARCODE_LIST = BASE_CACHE_DIR + "/barcode.json";
    public static String ROUTE = BASE_CACHE_DIR + "/route.txt";
    public static String LOCATION = BASE_CACHE_DIR + "/location.txt";
    public static final String STATISTICAL_DATA = BASE_CACHE_DIR + "/statistical";
    public static String DATA_SCREE_CONFIG = BASE_CACHE_DIR + "/data_screen_config.txt";
    public static String DEVICE_FLAGS = BASE_CACHE_DIR + "/device_flags.txt";
    public static final String EVALUATION_CONFIG = BASE_CACHE_DIR + "/evaluation.json";
    public static final String FIRMWARE_UPDATE_CONFIG = BASE_CACHE_DIR + "/firmware_update.json";
    public static final String APP_THEME_LIST = BASE_CACHE_DIR + "/themes.json";
    public static final String FACE_FEATURES = Constants.ACFACE_DIR + File.separator + "register" + File.separator + "features";
    public static final String FACE_IMGS = Constants.ACFACE_DIR + File.separator + "register" + File.separator + "imgs";
    public static final String REGISTER_FAILED = Constants.ACFACE_DIR + File.separator + "register" + File.separator + "failed";
    public static final String FACE_SYNC = FACE_FEATURES + File.separator + "/sync_record.txt";
    public static final String[] monitoringIp = {"192.168.2.112", "192.168.2.113", "192.168.2.114", "192.168.2.115",
            "192.168.2.116", "192.168.2.117", "192.168.2.118", "192.168.2.119", "192.168.2.120", "192.168.2.121"
    };
    /**
     * 对应以上ip的摄像头状态
     */
    public static boolean[] carmeraState = {false, false, false, false, false, false, false, false, false, false};

    /**
     * http协议头
     */
    public static final String PROTOCOL_HEADER = "https:";

    public static final String PROTOCOL_HEADER_HTTP = "http:";

    /**
     * 测试环境
     */
    public static final String DEV_HOST = "//devcloud.youyiyun.tech/";
//    public static final String DEV_HOST = "//devcloud.youyiyun.tech/recycling/";

    /**
     * 正式环境
     */
    public static final String HOST = "//cloud.youyiyun.tech/";
    public static String HXNH_HOST = "//hxnh.top/recycling/";

    //韩国服务器地址 http://everysolution.youyiyun.tech/management-sys/index
    public static final String ES_HOST = "//everysolution.youyiyun.tech/";
    //第三方websocket服务器地址
    public static String THR_WEBSOCKET_URL = "ws://devcloud.youyiyun.tech:8010/websocket";

    /**
     * web socket 地址
     */
    public static String WEB_SOCKET_URL = null;

    public static boolean IS_KOREA_DEV = false;
    public static String APP_VER;

    /**
     * 基本地址
     */
    public static String BASE_URL = PROTOCOL_HEADER + HOST;

    /**
     * 用户二维码登录地址
     */
    public static String USER_QR_LOGIN = BASE_URL + "c/recycling?";

    public static String DEVICE_TOKEN = "";

    public static String LOGIN_TYPE = "phone";
    public static String LOGIN_VALUE = "";

    //定时重启系统标志
    public static boolean SYS_REBOOT_FLAG = false;

    /**
     * 售货机后台管理 token
     */
    public static String SALE_MANAGER_TOKEN = "";

    /**
     * 当前选中类型(大分类)
     */
    public static String CURRENT_TYPE = "";

    /**
     * 当前选中类型名(大分类)
     */
    public static String CURRENT_TYPE_NAME = "";

    /**
     * 当前选中类型单位(大分类)
     */
    public static String CURRENT_TYPE_UNIT = "";
    //每日最小投递重量
    public static double MIN_POSTING_VALUE = 0;
    //每日投递次数
    public static int DAILY_POSTING_COUNT = 0;
    //今日已投递次数
    public static int DAILY_POSTED_COUNT = 0;

    /**
     * 当前选中类型单价(大分类)
     */
    public static double CURRENT_TYPE_PRICE = 0.00;

    /**
     * 当前选中箱子
     */
//    public static String CURRENT_BOX = "";

    /**
     * 当前类型编号
     */
    public static String CURRENT_TYPE_CODE = "00";

    /**
     * 当前箱号
     */
    public static int CURRENT_BOX_NUM = -1;

    /**
     * 当前箱子溢满度
     */
    public static int OVER_FiLL_DEGREE = 0;

    /**
     * 当前锁编号
     */
    public static int CURRENT_LOCK_NUM = 1;

    /**
     * 操作角色 0 垃圾投递者  1 回收员
     */
    public static int CURRENT_ROLE = 0;


    /**
     * IOT 状态信息
     */
    public static String IOT_STATUS_INFO = "";

    /**
     * 设备ID
     */
    public static String MAC_ADDRESS = ""; //510472053637534D05D3FF36

    /**
     * 固件版本
     */
    public static String FIRMWARE_VERSION = "";

    /**
     * 安卓版唯一标识
     */
    public static String ANDROID_DEVICE_ID = "";

    /**
     * 设备信息更新标识
     */
    public static boolean DEVICE_INFO_UPDATE = false;

    /**
     * 游艺云平台唯一ID
     */
    public static int YYY_DEVICE_ID = 999;

    public static int KID = 999;

    /**
     * 代理商ID
     */
    public static int AGENT_ID = 0;

    //小黄龙代理商ID
    public static int XHL_AGENT_ID = 1365;

    /**
     * 场地ID
     */
    public static int VENUE_ID = 0;

    /**
     * 服务电话
     */
    public static String SEVICE_PHONE = "";

    /**
     * logo
     */
    public static String BRAND_LOGO = "";

    /**
     * 品牌名
     */
    public static String BRAND_NAME = "";

    /**
     * 场地名
     */
    public static String ADDRESS_NAME = "";

    /**
     * 用户token
     */
    public static String USER_TOKEN = "";

    /**
     * 用户手机号码
     */
    public static String USER_PHONE = "";

    /**
     * 用户昵称
     */
    public static String USER_NICK_NAME = "";

    /**
     * 收集员姓名
     */
    public static String COLLECTOR_NAME = "";

    /**
     * 用户手机号码（隐藏中间四位用于显示）
     */
    public static String USER_PHONE_HIDE = "";

    /**
     * 公益账号标记
     */
    public static boolean IS_PUBLIC_ACCOUNT = false;

    /**
     * 回收员token
     */
    public static String RECYCLER_TOKEN = "";

    /**
     * 当前回收进度
     */
    public static int RECYCLE_PROGRESS = 1;

    /**
     * 设备码
     */
    public static String DEVICE_CODE = "";
    /**
     * 小程序码
     */
    public static String APPLETS_CODE_URL = "";

    /**
     * 用户登录码
     */
    public static String USER_LOGIN_CODE_URL = "";

    /**
     * 公众号码
     */
    public static String PUBLIC_CODE_URL = "";

    /**
     * 待机页面背景URL
     */
    public static String STANDBY_PAGE_URL = "";

    /**
     * 商品列表页背景
     */
    public static String PRODUCT_LIST_URL = "";

    /**
     * 箱子的行
     */
    public static int ROW = 0;

    /**
     * 箱子的列
     */
    public static int COL = 0;

    /**
     * 距离
     */
    public static int DISTANCE = 0;

    /**
     * 重量
     */
    public static int WEIGHT = 0;

    /**
     * 灯光开启时间
     */
//    public static String LIGHT_ON_TIME = "17:30";

    /**
     * 灯光关闭时间
     */
//    public static String LIGHT_OFF_TIME = "23:00";

    /**
     * 语音开启时间
     */
//    public static String AUDIO_ON_TIME = "09:00";

    /**
     * 语音关闭时间
     */
//    public static String AUDIO_OFF_TIME = "21:00";

    /**
     * 开机时间
     */
//    public static String POWER_ON_TIME = "05:10";

    /**
     * 关机时间
     */
//    public static String POWER_OFF_TIME = "23:00";

    /**
     * 箱子个数
     */
//    public static int BOX_COUNT = 2;
//    public static int DEVICE_FLAG = 0;

    /**
     * 摄像头安装位置
     */
//    public static int CAMERA_INSTALL_POSITION = 0;

    /**
     * 风扇开启时间间隔
     */
    public static String FAN_ON_INTERVAL = "15";

    /**
     * 电动门驱动时间
     */
    public static int DOOR_DRIVER_TIME = 10;

    /**
     * 积分商城开关
     */
    public static boolean INTERVAL_MAIL = false;

    /**
     * 是否允许使用儿童模式
     */
    public static boolean CAN_USE_CHILD_MODE = false;

    /**
     * 当前使用模式 0__成人 1__儿童
     */
    public static int CUR_USE_MODEL = 0;

    /**
     * 是否支持人脸识别
     */
    public static boolean FACE_LOGIN = false;

    /**
     * 是否支持语音登录
     */
    public static boolean AUDIO_LOGIN = false;

    /**
     * 是否支持压缩
     */
    public static boolean CAN_COMPRESS = false;

    /**
     * 是否支持IC卡
     */
    public static boolean CAN_SWIPE_IC = true;

    /**
     * 是否允许反扫描
     */
    public static boolean CAN_BACK_SCAN = true;

    /**
     * 是否支持门牌号登录
     */
    public static boolean CAN_DOOR_PLATE = false;

    /**
     * 是否支持公益账号登录
     */
    public static boolean CAN_PUBLIC_ACCOUNT = false;

    /**
     * 当前类型是否支持拍照
     */
    public static boolean CAN_TAKE_PHOTO = false;

    /**
     * 投递门类型
     */
    public static int DOOR_TYPE = 0;

    /**
     * 外部回收员支付ID
     */
    public static int PAY_RECORD_ID = 0;

    /**
     * 使用时亮灯
     */
//    public static boolean LIGHT_ON_WHEN_USE = false;

    /**
     * 屏幕方向
     */
//    public static int SCREEN_DIRECTION = 0;

    /**
     * 售货交易ID
     */

    /**
     * 当前锁编号(定时任务)
     */
    public static int CURRENT_LOCK_NUM_TIMING = 0;

    /**
     * 位置标记 区分是否是业务还是后台测试
     */
    public static boolean APP_BACKGROUND = false;

    /**
     * 网络级别  0/无网络 1/超弱网络 2/正常网络
     */
    public static int NET_LEVEL = 2;


    /**
     * 纠正反馈响应头
     */
    public static byte CURRENT_RESPOST_HEAD = 0x71;

    /**
     * 积分商城兑换/购买支付ID
     */
    public static String PURCHASE_RECORD_ID = "";

    /**
     * 是否在线
     */
    public static boolean IS_ONLINE = true;

    /**
     * 当前选中货道
     */
    public static String CUR_AISLE = "";

    /**
     * 开锁位置
     */
    public static int OPEN_LOCK_POSITION = 0;

    /**
     * 压缩杆驱杆时间
     */
    public static int COMPRESS_DRIVER_TIME = 1;

    /**
     * 是否允许自动开关机
     */
//    public static boolean SWITCH_POWER = false;

    /**
     * 商品购买方式
     */
//    public static int PURCHASE_STYLE = 0;
//    public static int IC_CART_PLACE = 0;

    /**
     * 是否安装物体探测器
     */
    public static boolean CAN_DETECET_OBJECT = true;

    /**
     * 数量
     */
    public static int QUANTITY = 0;

    public static final String ad_small_suffix = "?x-oss-process=image/resize,w_1080,h_1920,m_fill/auto-orient,1/quality,q_70";
    public static final String bottom_small_suffix = "?x-oss-process=image/resize,w_1080,h_768,m_fill/auto-orient,1/quality,q_70";
    public static final String small_suffix = "?x-oss-process=image/resize,w_200,h_200,m_fill/auto-orient,1/quality,q_70";

    /**
     * 当前出货的货道ID
     */
    public static int CUR_AISLE_ID = 0;

    public static String CUR_CHECK_AISLE_NAME = "";
    public static String CUR_AISES_NAME = "";

    //截图监控INDEX
    public static int SNAP_MONITOR_INDEX = -1;

    /**
     * 压缩功能已停止
     */
    public static boolean PERMIT_COMPRESS = false;

    /**
     * 当前压缩的箱体号
     */
    public static int CUR_COMPRESS_BOX_CODE = -1;

    /**
     * 音量高低
     */
    public static boolean VOLUME_HIGH = true;

    /**
     * 内容
     */
    public static String SPEECH_CONTENT = "";

    /**
     * 是否有可用的摄像头
     */
//    public static boolean HAVE_CAMERA = false;

    /**
     * 有效投递标记
     */
    public static boolean VAILD_DELIVERY_FLAG = false;

    /**
     * 开门标记
     */
    public static boolean OPEN_DOOR_FLAG = false;

    /**
     * 唤醒标记
     */
//    public static boolean WAKE_UP_FLAG = false;

    /**
     * 积分商城图片链接
     */
    public static String INTEGRAL_MAIL_IMG = "";

    /**
     * 是否允许后台上传
     */
    public static boolean CAN_UPLOAD = false;

    public static String PRODUCT_MODE = "";

    /**
     * 瓶子个数（用于记录日志）
     */
    public static int BOTTLE_RECORD_COUNT = 0;

    /**
     * 开门时间戳
     */
    public static long DOOR_OPEN_TIME_STAMP = 0;

    /**
     * 当前应用类型 标准板100001/垃芬奇版1/带摄像头拍照版2/上海四分类版3/宁波小末版101001/10.5寸屏二分类/四分类版（5）
     */
    public static int CUR_APP_TYPE = AppCurType.COMMON_VERSION;

    public interface AppCurType {
        //通用版本
        int COMMON_VERSION = 100001;
        //小末通用版本
        int XIAOMO_COMMON_VERSION = 101001;
        //10.5寸屏二分类/四分类
        int TEN_INCH_COMMON_VERSION = 102001;
        //拉分奇版
        int LAFENQI_VERSION = 103001;
        //医疗回收机
        int MEDICAL_VERSION = 104001;
        //移动回收车第一版
        int MOBILE_RECYCLING_VERSION = 105001;
        //移动回收车第二版
        int MOBILE_RECYCLING_VERSION2 = 105002;
        //数据屏
        int DATA_SCREEN = 106001;
        //人脸回收机
        int FACE_RECYCLING = 106002;
        //KFC版本回收
        int KFC_RECYCLING = 106003;
        //人脸识别全开版本
        int FACE_OPEN_ALL = 106004;
    }

    /**
     * 交易显示 0/人民币 1/积分
     */
    public static int BUSINESS_DISPLAY = 0;

    /**
     * 是否显示开发者信息
     */
    public static boolean CAN_DISPLAY_DEVELOPER_INFO = false;

    /**
     * 能否绑定垃圾袋
     */
    public static boolean CAN_BIND_GARBAGE_BAG = false;

    /**
     * 回收员人脸识别标记
     */
    public static boolean RECYCLER_FACE_FLAG = false;

    /**
     * 是否有监控录像
     */
    public static boolean CONFIG_POC_VIDEO = false;

    /**
     * 是否需要交接
     */
    public static boolean NEED_HAND_OVER = false;


    /**
     * 是否需要TTS播报
     */
    public static boolean NEED_TTS_PLAY = false;
    public static int TTS_TYPE = -1;

    /**
     * 是否需要评价
     */
    public static boolean NEED_EVALUATION = false;

    /**
     * 开始投递时间（时间戳）
     */
    public static long ORDER_START_TIME = 0;
    /**
     * 所有垃圾结束投递时间（时间戳）
     */
    public static long ORDER_END_TIME = 0;

    /**
     * 上报图片路径
     */
    public static String UPLOAD_IMG_PATH = "";

    /**
     * 订单ID
     */
    public static String ORDER_ID = "";

    /**
     * 开始投递时间
     */
    public static long DELIVERY_START_TIME = 0;

    /**
     * 投递口个数
     */
    public static int DELIVERY_DOOR_COUNT = 0;

    /**
     * 阿里云消息推送类型
     */
    public interface aLiPushMsgType {
        String APP_UPGRADE = "app_upgrade";
        String APP_UPGRADE_MANUAL = "app_upgrade_manual";
        String REFRESH_PRODUCT_LIST = "refresh";
        String RESTART_DEVICE = "restart_device";
        String USER_LOGIN = "user_login";
        String FIRMWARE_UPDATE = "firmware_update";
        String UPDATE_DEVICESTATUS = "update_deviceStatus";
        String PAY_OPEN = "pay_open_notify";//内部回收员支付后开箱子
        String CONTROL_DEVICE = "device_control";//运维端操作设备
        String BUY_NOTIFY = "buy_notify";//购买商品成功
        String PROTOCOL = "protocol";//服务器下方协议指令操控设备
        //{"msg_type":"reboot_app"}
        String REBOOT_APP = "reboot_app";//重启APP
        String REBOOT_SYS = "reboot_sys";//重启设备
        String REMOTELY_MODIFY_CONFIG = "modify_config";//远程修改设备配置文件
        String REMOTELY_START_COMPRESS = "start_compress";//远程开始压缩
        String REMOTELY_UPLOAD_DISTANCE = "upload_distance"; //远程开始测距
        String LIGHT_ON_OFF = "device_global_time";//开关灯时间
        String DEVELOPER_INFO = "developer_info";//开发者信息
        String IOT_PROTOCOL = "iot_protocol";//IOT-透传
        String WATCH_POC_VIDEO = "watch_poc_video";//查看投递视频
        //上传request日志 {"data":"20200323","msg_type":"upload_logger_request"}
        //oss://youyicloud-app/logger/9436/request/
        String UPLOAD_LOGGER_REQUEST = "upload_logger_request";
        //上传crash日志 {"data":"20200323","msg_type":"upload_logger_crash"}
        String UPLOAD_LOGGER_CRASH = "upload_logger_crash";
        String ACTIVE_AC_FACE = "active_ac_face";//激活人脸识别
        String SYSC_FILE = "sysc_file";//同步文件
        String THIRD_PARTY_EXCHANGE = "$remote_control";//第三方兑换商品
        String USER_FACE_IMG_CONFIG = "user_face_img_config";//服务端下发人脸图片
        String POC_UPLOAD = "poc_upload";//监控视频 图片上传
        String APP_CONFIG = "app_config";//服务端下发配置文件
        String DELIVERY_MODEL = "delivery_model";//修改有偿/公益方式投递 新加坡需求
        //{"msg_type":"exc_internal_cmd"}
        String EXC_INTERNAL_CMD = "exc_internal_cmd";
        //{"data":"/sdcard/AutoInstaller/","msg_type":"remove_local_file"}
        String REMOVE_LOCAL_FILE = "remove_local_file";
        String REFRESH_DEVICE = "refresh";//刷新设备
        String MONITOR_CHECK = "monitor_check";//检测监控摄像头
        String NOTIFY_FILE_UPLOAD = "file_upload";//图片重新上传
        String REQUEST_LOCATION_WEATHER = "request_location";//请求定位
        String UPDATE_VEHICLE_INFO = "refresh_merchant_vehicle";//车辆信息更新
        String INSTALL_APP = "install_app";
        String BASIC_INFO = "basicInfo";//基础数据
        String NETWORK_STATUS = "network";//网络状态
        String DEVICE_ERROR_MSG = "deviceEorrMsg";//设备错误状态
        String CAMERA_PICTURE = "cameraPicture";//监控图片信息
        String CAMERA_VIDEO = "cameraVideo";//监控视频信息
        String AD_INFO = "advInfo";//广告信息
        String DELETE_AD = "deleteAdv";//删除广告
        String DOWNLOAD_AD = "downloadAdv";//下载广告
        String REFRESH_ALL_ADD = "refreshAllAdv";//刷新设备所有广告（先删除缓存，再下载）
        String REFRESH_CONFIG = "refreshConfig";
    }

    public interface OperateType {
        int CLOSE = 0;
        int OPEN = 1;
        int UNKOWN = -1;
    }


    public interface NetStatus {
        int NO_NET = 0;
        int WEAK_NET = 1;
        int NORMAL_NET = 2;
    }

    /**
     * 设备设置类型
     */
    public interface DeviceSettingsType {
        int AILSE_MANAGER = 0;
        int AILSE_DETECT = 1;
        int DEFAULT_STOCT = 2;
        int FACTORY_SETTINGS = 3;
        int DEVICE_DETAIL = 4;
        int SOFT_SETTINGS = 5;
        int TUTORIAL = 6;
    }

    /**
     * 管理页面类型1
     */
    public interface ManagerPageType {
        int TUTORIAL = 0;
        int FACTORY_SETTINGS = 1;
        int DEVICE_DETAIL = 2;
        int TIRES_DETECT = 3;
        int TIRES_MANAGER = 4;
        int DEVICE_PARAMS = 5;
        int ACCOUNT_FORM = 6;
        int DEVICE_REGISTER = 7;
        int BACK = -1;
        int MAIN_MANAGER = 8;
    }

    public interface PassageType {

        int DELIVERY_ONE = 1;
        int DELIVERY_TWO = 2;
        int DELIVERY_THREE = 3;
        int RECYCLE_ONE = 4;
        int RECYCLE_TWO = 5;
        int COSTOM_ONE = 6;
        int COSTOM_TWO = 7;
        int COMPRESS = 15;
        int INNER_LIGHT = 16;
        int OUTER_LIGHT = 17;
        int FAN = 18;
        int HUMAN_INDUCTION = 21;
        int SMOKE_FEEL = 22;
        int WARM_FEEL = 23;
        int HUMAN_INDUCTION1 = 24;
        int HUMAN_INDUCTION2 = 27;
    }

    public interface LoginType {

        String PHONE = "phone";
        String FACE = "face";
        String IC_CARD = "icCard";
        String PUBLIC_ACCOUNT = "publicAccount";
        String BACK_SCAN = "backScan";
        String PLATE = "plate";
        String WECHAT = "wechat";
        String OPERATIONS = "operations";
    }

    public interface RoleType {
        //无用户
        int NO_USER = -1;
        //投递用户
        int DELIVERY = 0;
        //回收员
        int RECYCLER = 1;
        //交接员
        int HANDOVER = 2;
    }

    public static Integer maxVoucherContainer = 100; // 最大可投放的优惠券数量
    public static Integer maxBarcodeContainer = 100; // 最大可投放的条形码数量
    public static Integer maxRejectedContainer = 100; // 最大可投放的拒收物品数量
    public static Integer maxFraudAttempts = 100;   // 最大可投放的欺诈尝试数量

//    public static Double BottleHeightMultiple = 0.299;
    public static Double aiHeightRatio =0.881578;
    public static Double aiWidthRatio = 0.80909;

    public static Integer weightCorrection = 0;
    public static List<String> voucherList = new ArrayList<>();





}
