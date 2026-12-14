package ug;

import android.bluetooth.BluetoothDevice;
import android.bluetooth.BluetoothGatt;
import android.bluetooth.BluetoothGattCharacteristic;
import android.bluetooth.BluetoothGattService;
import android.content.Intent;
import android.os.Build;
import androidx.recyclerview.widget.LinearLayoutManager;
import com.google.android.material.button.MaterialButton;
import com.huawei.hms.adapter.internal.AvailableCode;
import com.oppwa.mobile.connect.BuildConfig;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes.dex */
public abstract class S {

    /* renamed from: a, reason: collision with root package name */
    public static final ConcurrentHashMap f55594a = new ConcurrentHashMap();

    /* renamed from: b, reason: collision with root package name */
    public static final UUID f55595b;

    static {
        UUID fromString = UUID.fromString("00002902-0000-1000-8000-00805f9b34fb");
        Intrinsics.c(fromString, "fromString(...)");
        f55595b = fromString;
    }

    public static final C4946s a(Q code, String str, String str2) {
        Intrinsics.d(code, "code");
        String valueOf = String.valueOf(code.a());
        if (str2 == null) {
            str2 = code.toString();
        }
        return new C4946s(valueOf, str, str2);
    }

    public static final BluetoothGatt b(String str) {
        Intrinsics.d(str, "<this>");
        return (BluetoothGatt) f55594a.get(str);
    }

    public static final Q c(int i10) {
        if (i10 == 143) {
            return Q.f55579j;
        }
        if (i10 == 257) {
            return Q.f55573d;
        }
        switch (i10) {
            case 1:
                return Q.f55586s;
            case 2:
                return Q.u;
            case 3:
                return Q.f55588v;
            case 4:
                return Q.f55585r;
            case 5:
                return Q.f55566D;
            case 6:
                return Q.f55590x;
            case 7:
                return Q.f55583p;
            case 8:
                return Q.f55567E;
            case 9:
                return Q.f55591y;
            case 10:
                return Q.m;
            case 11:
                return Q.f55584q;
            case 12:
                return Q.f55569G;
            case 13:
                return Q.f55584q;
            case 14:
                return Q.f55573d;
            case 15:
                return Q.f55568F;
            case 16:
                return Q.f55590x;
            case 17:
                return Q.f55573d;
            default:
                return Q.f55572c;
        }
    }

    public static final C4943o d(Intent intent) {
        if (!Intrinsics.areEqual(intent.getAction(), "android.bluetooth.device.action.BOND_STATE_CHANGED")) {
            return null;
        }
        BluetoothDevice bluetoothDevice = Build.VERSION.SDK_INT >= 33 ? (BluetoothDevice) intent.getParcelableExtra("android.bluetooth.device.extra.DEVICE", BluetoothDevice.class) : (BluetoothDevice) intent.getParcelableExtra("android.bluetooth.device.extra.DEVICE");
        if (bluetoothDevice == null) {
            return null;
        }
        return new C4943o(bluetoothDevice, intent.getIntExtra("android.bluetooth.device.extra.BOND_STATE", LinearLayoutManager.INVALID_OFFSET));
    }

    public static final BluetoothGattCharacteristic e(BluetoothGatt bluetoothGatt, String str, String str2) {
        BluetoothGattService service = bluetoothGatt.getService(UUID.fromString(str));
        if (service != null) {
            return service.getCharacteristic(UUID.fromString(str2));
        }
        return null;
    }

    public static final boolean f(BluetoothDevice bluetoothDevice) {
        Intrinsics.d(bluetoothDevice, "<this>");
        return bluetoothDevice.getBondState() == 12;
    }

    public static final boolean g(String str) {
        Intrinsics.d(str, "<this>");
        return b(str) != null;
    }

    public static final Q h(int i10) {
        if (i10 == 0) {
            return null;
        }
        if (i10 == 1) {
            return Q.f55576g;
        }
        if (i10 == 2) {
            return Q.f55577h;
        }
        if (i10 == 3) {
            return Q.f55564B;
        }
        if (i10 == 6) {
            return Q.f55579j;
        }
        if (i10 == 9) {
            return Q.m;
        }
        if (i10 == 11) {
            return Q.f55574e;
        }
        if (i10 == 30) {
            return Q.f55575f;
        }
        if (i10 == Integer.MAX_VALUE) {
            return Q.f55572c;
        }
        if (i10 == 200) {
            return Q.f55588v;
        }
        if (i10 != 201) {
            return null;
        }
        return Q.f55589w;
    }

    public static final String i(int i10) {
        switch (i10) {
            case 0:
                return null;
            case 1:
                return "Unknown HCI Command";
            case 2:
                return "Unknown Connection Identifier";
            case 3:
                return "Hardware Failure";
            case 4:
                return "Page Timeout";
            case 5:
                return "Authentication Failure";
            case 6:
                return "PIN or Key Missing";
            case 7:
                return "Memory Capacity Exceeded";
            case 8:
                return "Connection Timeout";
            case 9:
                return "Connection Limit Exceeded";
            case 10:
                return "Synchronous Connection Limit To A Device Exceeded";
            case 11:
                return "Connection Already Exists";
            case 12:
                return "Command Disallowed";
            case 13:
                return "Connection Rejected due to Limited Resources";
            case 14:
                return "Connection Rejected Due To Security Reasons";
            case 15:
                return "Connection Rejected due to Unacceptable BD_ADDR";
            case 16:
                return "Connection Accept Timeout Exceeded";
            case 17:
                return "Unsupported Feature or Parameter Value";
            case 18:
                return "Invalid HCI Command Parameters";
            case 19:
                return "Remote User Terminated Connection";
            case 20:
                return "Remote Device Terminated Connection due to Low Resources";
            case 21:
                return "Remote Device Terminated Connection due to Power Off";
            case 22:
                return "Connection Terminated By Local Host";
            case 23:
                return "Repeated Attempts";
            case BuildConfig.MIN_SDK_VERSION /* 24 */:
                return "Pairing Not Allowed";
            case AvailableCode.ERROR_ON_ACTIVITY_RESULT /* 25 */:
                return "Unknown LMP PDU";
            case AvailableCode.ERROR_NO_ACTIVITY /* 26 */:
                return "Unsupported Remote Feature / Unsupported LMP Feature";
            case AvailableCode.USER_IGNORE_PREVIOUS_POPUP /* 27 */:
                return "SCO Offset Rejected";
            case AvailableCode.APP_IS_BACKGROUND_OR_LOCKED /* 28 */:
                return "SCO Interval Rejected";
            case AvailableCode.HMS_IS_SPOOF /* 29 */:
                return "SCO Air Mode Rejected";
            case AvailableCode.USER_ALREADY_KNOWS_SERVICE_UNAVAILABLE /* 30 */:
                return "Invalid LMP Parameters / Invalid LL Parameters";
            case AvailableCode.CURRENT_SHOWING_SERVICE_UNAVAILABLE /* 31 */:
                return "Unspecified Error";
            case MaterialButton.ICON_GRAVITY_TEXT_TOP /* 32 */:
                return "Unsupported LMP Parameter Value / Unsupported LL Parameter Value";
            case BuildConfig.TARGET_SDK_VERSION /* 33 */:
                return "Role Change Not Allowed";
            case 34:
                return "LMP Response Timeout / LL Response Timeout";
            case 35:
                return "LMP Error Transaction Collision / LL Procedure Collision";
            case 36:
                return "LMP PDU Not Allowed";
            case 37:
                return "Encryption Mode Not Acceptable";
            case 38:
                return "Link Key cannot be Changed";
            case 39:
                return "Requested QoS Not Supported";
            case 40:
                return "Instant Passed";
            case 41:
                return "Pairing With Unit Key Not Supported";
            case 42:
                return "Different Transaction Collision";
            case 43:
                return "Reserved for future use";
            case 44:
                return "QoS Unacceptable Parameter";
            case 45:
                return "QoS Rejected";
            case 46:
                return "Channel Classification Not Supported";
            case 47:
                return "Insufficient Security";
            case 48:
                return "Parameter Out Of Mandatory Range";
            case 49:
                return "Reserved for future use";
            case 50:
                return "Role Switch Pending";
            case 51:
                return "Reserved for future use";
            case 52:
                return "Reserved Slot Violation";
            case 53:
                return "Role Switch Failed";
            case 54:
                return "Extended Inquiry Response Too Large";
            case 55:
                return "Secure Simple Pairing Not Supported By Host";
            case 56:
                return "Host Busy - Pairing";
            case 57:
                return "Connection Rejected due to No Suitable Channel Found";
            case 58:
                return "Controller Busy";
            case 59:
                return "Unacceptable Connection Parameters";
            case 60:
                return "Advertising Timeout";
            case 61:
                return "Connection Terminated due to MIC Failure";
            case 62:
                return "Connection Failed to be Established / Synchronization Timeout";
            case 63:
                return "MAC Connection Failed";
            case 64:
                return "Coarse Clock Adjustment Rejected but Will Try to Adjust Using Clock Dragging";
            case 65:
                return "Type0 Submap Not Defined";
            case 66:
                return "Unknown Advertising Identifier";
            case 67:
                return "Limit Reached";
            case 68:
                return "Operation Cancelled by Host";
            case 69:
                return "Packet Too Long";
            default:
                return j0.f.f(i10, "Unknown Error ");
        }
    }

    public static final BluetoothGatt j(String str) {
        BluetoothGatt b7 = b(str);
        if (b7 != null) {
            return b7;
        }
        throw a(Q.f55581l, "Unknown deviceId: ".concat(str), null);
    }
}
