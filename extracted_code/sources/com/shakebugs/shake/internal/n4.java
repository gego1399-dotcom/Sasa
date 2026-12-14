package com.shakebugs.shake.internal;

import android.content.Context;
import com.shakebugs.shake.R;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes4.dex */
public final class n4 {

    /* renamed from: b, reason: collision with root package name */
    public static final a f40862b = new a(null);

    /* renamed from: a, reason: collision with root package name */
    private final Context f40863a;

    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private a() {
        }
    }

    public n4(Context context) {
        Intrinsics.d(context, "context");
        this.f40863a = context;
    }

    public final String a(String networkType) {
        Intrinsics.d(networkType, "networkType");
        if (!e9.a(networkType)) {
            return null;
        }
        switch (Integer.parseInt(networkType)) {
            case 1:
                return "HDPI";
            case 2:
                return "EDGE";
            case 3:
                return "UMTS";
            case 4:
                return "CDMA";
            case 5:
                return "EVDO revision 0";
            case 6:
                return "EVDO revision A";
            case 7:
                return "1xRTT";
            case 8:
                return "HSDPA";
            case 9:
                return "HSUPA";
            case 10:
                return "HSPA";
            case 11:
                return "iDen";
            case 12:
                return "EVDO revision B";
            case 13:
                return "LTE";
            case 14:
                return "eHRPD";
            case 15:
                return "HSPAP";
            case 16:
                return "GPRS";
            case 17:
                return "TD_SCDMA";
            case 18:
                return "IWLAN";
            case 19:
            default:
                String string = this.f40863a.getString(R.string.shake_sdk_inspect_ticket_unknown);
                Intrinsics.c(string, "context.getString(R.stri…k_inspect_ticket_unknown)");
                return string;
            case 20:
                return "NR";
        }
    }
}
