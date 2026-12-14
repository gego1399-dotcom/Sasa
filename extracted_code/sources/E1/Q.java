package E1;

import android.app.Notification;
import android.app.PendingIntent;
import android.app.RemoteInput;
import android.content.Context;
import android.os.Build;
import android.os.Bundle;
import android.text.TextUtils;
import android.widget.RemoteViews;
import androidx.core.graphics.drawable.IconCompat;
import com.talabat.R;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import y.C5264g;

/* loaded from: classes3.dex */
public final class Q implements InterfaceC0271k {

    /* renamed from: a, reason: collision with root package name */
    public final Context f3650a;

    /* renamed from: b, reason: collision with root package name */
    public final Notification.Builder f3651b;

    /* renamed from: c, reason: collision with root package name */
    public final C0280u f3652c;

    /* renamed from: d, reason: collision with root package name */
    public final Bundle f3653d = new Bundle();

    public Q(C0280u c0280u) {
        ArrayList arrayList;
        int i10;
        Bundle[] bundleArr;
        ArrayList arrayList2;
        ArrayList arrayList3;
        C0277q a2;
        this.f3652c = c0280u;
        Context context = c0280u.f3733a;
        ArrayList arrayList4 = c0280u.f3732B;
        ArrayList arrayList5 = c0280u.f3735c;
        ArrayList arrayList6 = c0280u.f3736d;
        this.f3650a = context;
        Notification.Builder builder = new Notification.Builder(context, c0280u.f3751v);
        this.f3651b = builder;
        Notification notification = c0280u.f3731A;
        Bundle[] bundleArr2 = null;
        int i11 = 2;
        int i12 = 0;
        builder.setWhen(notification.when).setSmallIcon(notification.icon, notification.iconLevel).setContent(notification.contentView).setTicker(notification.tickerText, null).setVibrate(notification.vibrate).setLights(notification.ledARGB, notification.ledOnMS, notification.ledOffMS).setOngoing((notification.flags & 2) != 0).setOnlyAlertOnce((notification.flags & 8) != 0).setAutoCancel((notification.flags & 16) != 0).setDefaults(notification.defaults).setContentTitle(c0280u.f3737e).setContentText(c0280u.f3738f).setContentInfo(null).setContentIntent(c0280u.f3739g).setDeleteIntent(notification.deleteIntent).setFullScreenIntent(null, (notification.flags & 128) != 0).setNumber(c0280u.f3741i).setProgress(0, 0, false);
        IconCompat iconCompat = c0280u.f3740h;
        builder.setLargeIcon(iconCompat == null ? null : iconCompat.f(context));
        builder.setSubText(c0280u.m).setUsesChronometer(false).setPriority(c0280u.f3742j);
        N n = c0280u.f3744l;
        if (n instanceof C0283x) {
            C0283x c0283x = (C0283x) n;
            PendingIntent pendingIntent = c0283x.f3759d;
            C0277q a10 = pendingIntent == null ? c0283x.a(R.drawable.ic_call_decline, R.string.call_notification_hang_up_action, c0283x.f3763h, R.color.call_notification_decline_color, c0283x.f3760e) : c0283x.a(R.drawable.ic_call_decline, R.string.call_notification_decline_action, c0283x.f3763h, R.color.call_notification_decline_color, pendingIntent);
            PendingIntent pendingIntent2 = c0283x.f3758c;
            if (pendingIntent2 == null) {
                a2 = null;
            } else {
                boolean z5 = c0283x.f3761f;
                a2 = c0283x.a(z5 ? R.drawable.ic_call_answer_video : R.drawable.ic_call_answer, z5 ? R.string.call_notification_answer_video_action : R.string.call_notification_answer_action, c0283x.f3762g, R.color.call_notification_answer_color, pendingIntent2);
            }
            ArrayList arrayList7 = new ArrayList(3);
            arrayList7.add(a10);
            ArrayList arrayList8 = c0283x.mBuilder.f3734b;
            if (arrayList8 != null) {
                Iterator it = arrayList8.iterator();
                while (it.hasNext()) {
                    C0277q c0277q = (C0277q) it.next();
                    c0277q.getClass();
                    if (!c0277q.f3718a.getBoolean("key_action_priority")) {
                        arrayList7.add(c0277q);
                        i11--;
                    }
                    if (a2 != null && i11 == 1) {
                        arrayList7.add(a2);
                        i11--;
                    }
                }
            }
            if (a2 != null && i11 >= 1) {
                arrayList7.add(a2);
            }
            Iterator it2 = arrayList7.iterator();
            while (it2.hasNext()) {
                a((C0277q) it2.next());
            }
        } else {
            Iterator it3 = c0280u.f3734b.iterator();
            while (it3.hasNext()) {
                a((C0277q) it3.next());
            }
        }
        Bundle bundle = c0280u.f3746p;
        if (bundle != null) {
            this.f3653d.putAll(bundle);
        }
        this.f3651b.setShowWhen(c0280u.f3743k);
        this.f3651b.setLocalOnly(c0280u.n);
        this.f3651b.setGroup(null);
        this.f3651b.setSortKey(null);
        this.f3651b.setGroupSummary(false);
        this.f3651b.setCategory(c0280u.f3745o);
        this.f3651b.setColor(c0280u.f3747q);
        this.f3651b.setVisibility(c0280u.f3748r);
        this.f3651b.setPublicVersion(c0280u.f3749s);
        this.f3651b.setSound(notification.sound, notification.audioAttributes);
        if (Build.VERSION.SDK_INT < 28) {
            if (arrayList5 == null) {
                arrayList3 = null;
            } else {
                arrayList3 = new ArrayList(arrayList5.size());
                Iterator it4 = arrayList5.iterator();
                while (it4.hasNext()) {
                    a0 a0Var = (a0) it4.next();
                    CharSequence charSequence = a0Var.f3669a;
                    String str = a0Var.f3671c;
                    if (str == null) {
                        if (charSequence != null) {
                            str = "name:" + ((Object) charSequence);
                        } else {
                            str = "";
                        }
                    }
                    arrayList3.add(str);
                }
            }
            if (arrayList3 != null) {
                if (arrayList4 == null) {
                    arrayList4 = arrayList3;
                } else {
                    C5264g c5264g = new C5264g(arrayList4.size() + arrayList3.size());
                    c5264g.addAll(arrayList3);
                    c5264g.addAll(arrayList4);
                    arrayList4 = new ArrayList(c5264g);
                }
            }
        }
        if (arrayList4 != null && !arrayList4.isEmpty()) {
            Iterator it5 = arrayList4.iterator();
            while (it5.hasNext()) {
                this.f3651b.addPerson((String) it5.next());
            }
        }
        if (arrayList6.size() > 0) {
            if (c0280u.f3746p == null) {
                c0280u.f3746p = new Bundle();
            }
            Bundle bundle2 = c0280u.f3746p.getBundle("android.car.EXTENSIONS");
            bundle2 = bundle2 == null ? new Bundle() : bundle2;
            Bundle bundle3 = new Bundle(bundle2);
            Bundle bundle4 = new Bundle();
            int i13 = 0;
            while (i13 < arrayList6.size()) {
                String num = Integer.toString(i13);
                C0277q c0277q2 = (C0277q) arrayList6.get(i13);
                Bundle bundle5 = new Bundle();
                IconCompat a11 = c0277q2.a();
                Bundle bundle6 = c0277q2.f3718a;
                bundle5.putInt("icon", a11 != null ? a11.d() : i12);
                bundle5.putCharSequence("title", c0277q2.f3724g);
                bundle5.putParcelable("actionIntent", c0277q2.f3725h);
                Bundle bundle7 = bundle6 != null ? new Bundle(bundle6) : new Bundle();
                bundle7.putBoolean("android.support.allowGeneratedReplies", c0277q2.f3721d);
                bundle5.putBundle("extras", bundle7);
                c0[] c0VarArr = c0277q2.f3720c;
                if (c0VarArr == null) {
                    arrayList2 = arrayList5;
                    bundleArr = bundleArr2;
                } else {
                    bundleArr = new Bundle[c0VarArr.length];
                    arrayList2 = arrayList5;
                    int i14 = 0;
                    while (i14 < c0VarArr.length) {
                        c0 c0Var = c0VarArr[i14];
                        ArrayList arrayList9 = arrayList6;
                        Bundle bundle8 = new Bundle();
                        c0Var.getClass();
                        int i15 = i13;
                        int i16 = i14;
                        bundle8.putString("resultKey", "key_text_reply");
                        bundle8.putCharSequence("label", null);
                        bundle8.putCharSequenceArray("choices", null);
                        bundle8.putBoolean("allowFreeFormInput", true);
                        bundle8.putBundle("extras", c0Var.f3682a);
                        HashSet hashSet = c0Var.f3683b;
                        if (!hashSet.isEmpty()) {
                            ArrayList<String> arrayList10 = new ArrayList<>(hashSet.size());
                            Iterator it6 = hashSet.iterator();
                            while (it6.hasNext()) {
                                arrayList10.add((String) it6.next());
                            }
                            bundle8.putStringArrayList("allowedDataTypes", arrayList10);
                        }
                        bundleArr[i16] = bundle8;
                        i14 = i16 + 1;
                        arrayList6 = arrayList9;
                        i13 = i15;
                    }
                }
                ArrayList arrayList11 = arrayList6;
                int i17 = i13;
                bundle5.putParcelableArray("remoteInputs", bundleArr);
                bundle5.putBoolean("showsUserInterface", c0277q2.f3722e);
                bundle5.putInt("semanticAction", 0);
                bundle4.putBundle(num, bundle5);
                i13 = i17 + 1;
                arrayList5 = arrayList2;
                arrayList6 = arrayList11;
                bundleArr2 = null;
                i12 = 0;
            }
            arrayList = arrayList5;
            bundle2.putBundle("invisible_actions", bundle4);
            bundle3.putBundle("invisible_actions", bundle4);
            if (c0280u.f3746p == null) {
                c0280u.f3746p = new Bundle();
            }
            c0280u.f3746p.putBundle("android.car.EXTENSIONS", bundle2);
            this.f3653d.putBundle("android.car.EXTENSIONS", bundle3);
        } else {
            arrayList = arrayList5;
        }
        int i18 = Build.VERSION.SDK_INT;
        this.f3651b.setExtras(c0280u.f3746p);
        this.f3651b.setRemoteInputHistory(null);
        RemoteViews remoteViews = c0280u.f3750t;
        if (remoteViews != null) {
            this.f3651b.setCustomContentView(remoteViews);
        }
        RemoteViews remoteViews2 = c0280u.u;
        if (remoteViews2 != null) {
            this.f3651b.setCustomBigContentView(remoteViews2);
        }
        this.f3651b.setBadgeIconType(0);
        this.f3651b.setSettingsText(null);
        this.f3651b.setShortcutId(c0280u.f3752w);
        this.f3651b.setTimeoutAfter(c0280u.f3753x);
        this.f3651b.setGroupAlertBehavior(0);
        if (!TextUtils.isEmpty(c0280u.f3751v)) {
            this.f3651b.setSound(null).setDefaults(0).setLights(0, 0, 0).setVibrate(null);
        }
        if (i18 >= 28) {
            Iterator it7 = arrayList.iterator();
            while (it7.hasNext()) {
                a0 a0Var2 = (a0) it7.next();
                Notification.Builder builder2 = this.f3651b;
                a0Var2.getClass();
                AbstractC0274n.a(builder2, AbstractC0274n.h(a0Var2));
            }
        }
        int i19 = Build.VERSION.SDK_INT;
        if (i19 >= 29) {
            AbstractC0266f.c(this.f3651b, c0280u.f3755z);
            AbstractC0266f.d(this.f3651b);
        }
        if (i19 >= 31 && (i10 = c0280u.f3754y) != 0) {
            O.b(this.f3651b, i10);
        }
        if (i19 >= 36) {
            P.b(this.f3651b);
        }
    }

    public final void a(C0277q c0277q) {
        IconCompat a2 = c0277q.a();
        boolean z5 = c0277q.f3721d;
        Bundle bundle = c0277q.f3718a;
        Notification.Action.Builder builder = new Notification.Action.Builder(a2 != null ? a2.f(null) : null, c0277q.f3724g, c0277q.f3725h);
        c0[] c0VarArr = c0277q.f3720c;
        if (c0VarArr != null) {
            RemoteInput[] remoteInputArr = new RemoteInput[c0VarArr.length];
            for (int i10 = 0; i10 < c0VarArr.length; i10++) {
                c0 c0Var = c0VarArr[i10];
                c0Var.getClass();
                RemoteInput.Builder addExtras = new RemoteInput.Builder("key_text_reply").setLabel(null).setChoices(null).setAllowFreeFormInput(true).addExtras(c0Var.f3682a);
                Iterator it = c0Var.f3683b.iterator();
                while (it.hasNext()) {
                    addExtras.setAllowDataType((String) it.next(), true);
                }
                if (Build.VERSION.SDK_INT >= 29) {
                    AbstractC0266f.f(addExtras);
                }
                remoteInputArr[i10] = addExtras.build();
            }
            for (RemoteInput remoteInput : remoteInputArr) {
                builder.addRemoteInput(remoteInput);
            }
        }
        Bundle bundle2 = bundle != null ? new Bundle(bundle) : new Bundle();
        bundle2.putBoolean("android.support.allowGeneratedReplies", z5);
        int i11 = Build.VERSION.SDK_INT;
        builder.setAllowGeneratedReplies(z5);
        bundle2.putInt("android.support.action.semanticAction", 0);
        if (i11 >= 28) {
            AbstractC0274n.g(builder);
        }
        if (i11 >= 29) {
            AbstractC0266f.e(builder);
        }
        if (i11 >= 31) {
            O.a(builder);
        }
        bundle2.putBoolean("android.support.action.showsUserInterface", c0277q.f3722e);
        builder.addExtras(bundle2);
        this.f3651b.addAction(builder.build());
    }
}
