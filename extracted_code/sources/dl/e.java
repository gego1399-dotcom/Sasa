package Dl;

import Re.h;
import Re.k;
import com.adjust.sdk.network.ErrorCodes;
import com.huawei.hms.android.SystemUtils;
import com.huawei.hms.flutter.map.constants.Param;
import g0.AbstractC3328c;
import java.util.HashMap;

/* loaded from: classes4.dex */
public final class e extends HashMap {
    public e() {
        put("alias", 1010);
        put("allScroll", 1013);
        put("basic", 1000);
        put("cell", Integer.valueOf(ErrorCodes.SSL_HANDSHAKE_EXCEPTION));
        put("click", 1002);
        put("contextMenu", 1001);
        put("copy", 1011);
        put("forbidden", 1012);
        put("grab", 1020);
        put("grabbing", 1021);
        put("help", 1003);
        put("move", 1013);
        put("none", 0);
        put("noDrop", 1012);
        put("precise", Integer.valueOf(ErrorCodes.IO_EXCEPTION));
        put("text", 1008);
        put("resizeColumn", 1014);
        put("resizeDown", 1015);
        put("resizeUpLeft", 1016);
        put("resizeDownRight", 1017);
        put("resizeLeft", 1014);
        put("resizeLeftRight", 1014);
        put("resizeRight", 1014);
        put("resizeRow", 1015);
        put("resizeUp", 1015);
        put("resizeUpDown", 1015);
        put("resizeUpLeft", 1017);
        put("resizeUpRight", 1016);
        put("resizeUpLeftDownRight", 1017);
        put("resizeUpRightDownLeft", 1016);
        put("verticalText", 1009);
        put("wait", Integer.valueOf(ErrorCodes.PROTOCOL_EXCEPTION));
        put(Param.ZOOM_IN, 1018);
        put(Param.ZOOM_OUT, 1019);
    }

    public e(fg.a aVar, Re.e eVar, k kVar) {
        String str;
        h j10 = eVar.j(kVar.f14425a, eVar.o(kVar));
        int m = j10 == null ? 12 : eVar.m(Re.e.k(kVar), j10);
        int i10 = kVar.f14425a;
        switch (AbstractC3328c.d(m)) {
            case 0:
                str = "fixedLine";
                break;
            case 1:
                str = "mobile";
                break;
            case 2:
                str = "fixedOrMobile";
                break;
            case 3:
                str = "tollFree";
                break;
            case 4:
                str = "premiumRate";
                break;
            case 5:
                str = "sharedCost";
                break;
            case 6:
                str = "voip";
                break;
            case 7:
                str = "personalNumber";
                break;
            case 8:
                str = "pager";
                break;
            case 9:
                str = "uan";
                break;
            case 10:
                str = "voicemail";
                break;
            case 11:
                str = SystemUtils.UNKNOWN;
                break;
            default:
                str = "notParsed";
                break;
        }
        put("type", str);
        put("e164", eVar.d(kVar, 1));
        put("international", eVar.d(kVar, 2));
        put("national", eVar.d(kVar, 3));
        put("country_code", String.valueOf(i10));
        put("region_code", String.valueOf(eVar.o(kVar)));
        put("national_number", String.valueOf(kVar.f14426b));
    }
}
