package Yg;

import E1.C0280u;
import E1.C0285z;
import android.app.Notification;
import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.graphics.Bitmap;
import android.graphics.Color;
import android.net.Uri;
import android.util.Log;
import android.widget.RemoteViews;
import com.oppwa.mobile.connect.checkout.uicomponent.UiComponentContainer;
import com.talabat.R;
import kotlin.Pair;
import kotlin.collections.y;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* loaded from: classes4.dex */
public final class c {

    /* renamed from: b, reason: collision with root package name */
    public static final int[] f18846b = {R.id.segment_icon_1, R.id.segment_icon_2, R.id.segment_icon_3, R.id.segment_icon_4};

    /* renamed from: c, reason: collision with root package name */
    public static final int[] f18847c = {R.id.segment_separator_1, R.id.segment_separator_2, R.id.segment_separator_3, R.id.segment_separator_4};

    /* renamed from: d, reason: collision with root package name */
    public static final int[] f18848d = {R.id.segment_separator_wrapper_1, R.id.segment_separator_wrapper_2, R.id.segment_separator_wrapper_3, R.id.segment_separator_wrapper_4};

    /* renamed from: e, reason: collision with root package name */
    public static final Object f18849e = y.q(new Pair("vendorFilled", 2131231133), new Pair("preparingFoodFilled", 2131231129), new Pair("deliveryBikeFilled", 2131231097), new Pair("locationPinFilled", 2131231120), new Pair("confirming", 2131231095), new Pair(UiComponentContainer.RESULT_CANCELLED, 2131231088), new Pair("checkmark.circle.fill", 2131231091), new Pair("cart.fill", 2131231132));

    /* renamed from: a, reason: collision with root package name */
    public final Context f18850a;

    public c(Context context) {
        this.f18850a = context;
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [java.lang.Object, java.util.Map] */
    public static int c(a aVar) {
        Integer num = (Integer) f18849e.get(aVar.f18837a);
        if (num != null) {
            return num.intValue();
        }
        return 2131231096;
    }

    public static int d(int i10, String str) {
        if (str != null && !StringsKt.G1(str)) {
            try {
                return Color.parseColor(kotlin.text.p.m1(str, "#", false) ? str : "#".concat(str));
            } catch (IllegalArgumentException e10) {
                Log.w("LiveNotificationBuilder", "Invalid color hex '" + str + "', falling back to default", e10);
            }
        }
        return i10;
    }

    public final Notification a(d data, Bitmap bitmap) {
        String str;
        boolean z5;
        String str2;
        n nVar;
        n nVar2;
        Intrinsics.d(data, "data");
        b bVar = data.f18852b;
        Context context = this.f18850a;
        RemoteViews remoteViews = new RemoteViews(context.getPackageName(), R.layout.notification_live_tracking);
        RemoteViews remoteViews2 = new RemoteViews(context.getPackageName(), R.layout.notification_live_tracking_collapsed);
        boolean z6 = data.f18854d;
        remoteViews.setInt(R.id.live_activity_root, "setLayoutDirection", z6 ? 1 : 0);
        remoteViews.setInt(R.id.live_activity_header, "setLayoutDirection", z6 ? 1 : 0);
        remoteViews2.setInt(R.id.live_activity_root, "setLayoutDirection", z6 ? 1 : 0);
        if (bitmap != null) {
            remoteViews.setImageViewBitmap(R.id.vendor_icon, bitmap);
            remoteViews.setViewVisibility(R.id.vendor_icon, 0);
            remoteViews2.setImageViewBitmap(R.id.vendor_icon_collapsed, bitmap);
            remoteViews2.setViewVisibility(R.id.vendor_icon_collapsed, 0);
        }
        boolean z10 = (context.getResources().getConfiguration().uiMode & 48) == 32;
        String str3 = "";
        String str4 = bVar != null ? bVar.f18838a : "";
        if (bVar == null || (str = bVar.f18839b) == null) {
            str = str4;
        }
        String str5 = bVar != null ? bVar.f18840c : null;
        String str6 = bVar != null ? bVar.f18841d : null;
        String str7 = bVar != null ? bVar.f18842e : null;
        boolean z11 = ((bVar != null ? bVar.f18843f : null) == null || ((bVar != null ? bVar.f18844g : null) != null)) ? false : true;
        remoteViews.setTextViewText(R.id.notification_title, str4);
        int i10 = h.f18863a;
        remoteViews.setTextColor(R.id.notification_title, z10 ? h.f18867e : h.f18866d);
        remoteViews2.setTextViewText(R.id.notification_title, str);
        remoteViews2.setTextColor(R.id.notification_title, z10 ? h.f18867e : h.f18866d);
        if (str5 != null) {
            remoteViews.setTextViewText(R.id.notification_subtitle, str5);
            remoteViews.setTextColor(R.id.notification_subtitle, z10 ? h.f18869g : h.f18868f);
            remoteViews.setViewVisibility(R.id.notification_subtitle, 0);
            if (z11) {
                remoteViews2.setViewVisibility(R.id.notification_subtitle, 8);
            } else {
                remoteViews2.setTextViewText(R.id.notification_subtitle, str5);
                remoteViews2.setTextColor(R.id.notification_subtitle, z10 ? h.f18869g : h.f18868f);
                remoteViews2.setViewVisibility(R.id.notification_subtitle, 0);
            }
        } else {
            remoteViews.setViewVisibility(R.id.notification_subtitle, 8);
            remoteViews2.setViewVisibility(R.id.notification_subtitle, 8);
        }
        if (str6 != null) {
            int d7 = d(z10 ? h.f18869g : h.f18868f, str7);
            remoteViews2.setTextViewText(R.id.collapsed_notification_subtitle, str6);
            remoteViews2.setTextColor(R.id.collapsed_notification_subtitle, d7);
            remoteViews2.setViewVisibility(R.id.collapsed_notification_subtitle, 0);
        } else {
            remoteViews2.setViewVisibility(R.id.collapsed_notification_subtitle, 8);
        }
        String str8 = bVar != null ? bVar.f18841d : null;
        boolean z12 = (bVar != null ? bVar.f18844g : null) != null;
        if ((bVar != null ? bVar.f18843f : null) == null || z12) {
            remoteViews.setViewVisibility(R.id.progress_bar_container, 8);
            remoteViews2.setViewVisibility(R.id.progress_bar_container, 8);
        } else {
            remoteViews.setViewVisibility(R.id.progress_bar_container, 0);
            if (bVar != null && (nVar2 = bVar.f18843f) != null) {
                b(remoteViews, nVar2, z6);
            }
            if (str8 != null) {
                remoteViews2.setViewVisibility(R.id.progress_bar_container, 8);
            } else {
                remoteViews2.setViewVisibility(R.id.progress_bar_container, 0);
                if (bVar != null && (nVar = bVar.f18843f) != null) {
                    b(remoteViews2, nVar, z6);
                }
            }
        }
        p pVar = bVar != null ? bVar.f18844g : null;
        if (pVar != null) {
            remoteViews.setTextViewText(R.id.status_banner_text, pVar.f18901a);
            remoteViews.setTextColor(R.id.status_banner_text, h.f18870h);
            z5 = false;
            remoteViews.setViewVisibility(R.id.status_banner, 0);
            a aVar = pVar.f18902b;
            if (aVar != null) {
                remoteViews.setImageViewResource(R.id.status_banner_icon, c(aVar));
                remoteViews.setViewVisibility(R.id.status_banner_icon, 0);
            } else {
                remoteViews.setViewVisibility(R.id.status_banner_icon, 8);
            }
        } else {
            z5 = false;
            remoteViews.setViewVisibility(R.id.status_banner, 8);
        }
        boolean z13 = data.f18853c != null ? true : z5;
        if (bVar != null && (str2 = bVar.f18839b) != null) {
            str3 = str2;
        } else if (bVar != null) {
            str3 = bVar.f18838a;
        }
        C0280u c0280u = new C0280u(context, "live_activity_high");
        String packageName = context.getPackageName();
        int identifier = context.getResources().getIdentifier("talabat_notification_small_white", "mipmap", packageName);
        if (identifier == 0 && (identifier = context.getResources().getIdentifier("ic_launcher", "mipmap", packageName)) == 0) {
            identifier = 2131231096;
        }
        c0280u.f3731A.icon = identifier;
        c0280u.f3747q = h.f18863a;
        c0280u.f3737e = C0280u.c(str3);
        c0280u.f3738f = null;
        c0280u.q(new C0285z());
        c0280u.f3750t = remoteViews2;
        c0280u.u = remoteViews;
        c0280u.k(2, !z13);
        c0280u.k(8, true);
        c0280u.f3742j = 1;
        c0280u.f3754y = 1;
        String str9 = data.f18851a;
        Intent intent = new Intent("android.intent.action.VIEW", Uri.parse("talabat:///order-tracking?orderId=" + str9 + "&eventOrigin=LiveActivity&shouldClearNavigationStack=true&utm_source=talabat_app&utm_medium=live_activity"));
        intent.setFlags(335544320);
        PendingIntent activity = PendingIntent.getActivity(context, str9.hashCode(), intent, 201326592);
        Intrinsics.c(activity, "getActivity(...)");
        c0280u.f3739g = activity;
        c0280u.k(16, z13);
        Notification b7 = c0280u.b();
        Intrinsics.c(b7, "build(...)");
        return b7;
    }

    /* JADX WARN: Code restructure failed: missing block: B:65:0x0169, code lost:
    
        if ((r2 / 1000.0d) >= r6.doubleValue()) goto L68;
     */
    /* JADX WARN: Removed duplicated region for block: B:108:0x023f A[EDGE_INSN: B:108:0x023f->B:109:0x023f BREAK  A[LOOP:3: B:52:0x0113->B:92:0x022e], SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:111:0x024c A[LOOP:4: B:110:0x024a->B:111:0x024c, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:115:0x0269  */
    /* JADX WARN: Removed duplicated region for block: B:119:0x026c  */
    /* JADX WARN: Removed duplicated region for block: B:120:0x010d  */
    /* JADX WARN: Removed duplicated region for block: B:121:0x00a7  */
    /* JADX WARN: Removed duplicated region for block: B:122:0x0066  */
    /* JADX WARN: Removed duplicated region for block: B:123:0x005f  */
    /* JADX WARN: Removed duplicated region for block: B:124:0x0052  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x004f  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x005c  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0063  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x007f  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x00a5  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x00ae  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x0120  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x01d5  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x01f6  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x020a A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:95:0x01d8  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void b(android.widget.RemoteViews r34, Yg.n r35, boolean r36) {
        /*
            Method dump skipped, instructions count: 626
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: Yg.c.b(android.widget.RemoteViews, Yg.n, boolean):void");
    }
}
