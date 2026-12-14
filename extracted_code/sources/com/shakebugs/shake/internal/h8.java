package com.shakebugs.shake.internal;

import com.shakebugs.shake.form.ShakePicker;
import com.shakebugs.shake.form.ShakeTextInput;
import com.shakebugs.shake.internal.domain.models.ActivityHistory;
import com.shakebugs.shake.internal.domain.models.Attachment;
import com.shakebugs.shake.internal.domain.models.CustomField;
import com.shakebugs.shake.internal.domain.models.ShakeReport;
import com.shakebugs.shake.internal.domain.models.TouchEvent;
import com.shakebugs.shake.report.ShakeFile;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes4.dex */
public final class h8 {

    /* renamed from: a, reason: collision with root package name */
    private final ba f40620a;

    /* renamed from: b, reason: collision with root package name */
    private final l6 f40621b;

    public h8(ba touchTracker, l6 reportManager) {
        Intrinsics.d(touchTracker, "touchTracker");
        Intrinsics.d(reportManager, "reportManager");
        this.f40620a = touchTracker;
        this.f40621b = reportManager;
    }

    public static /* synthetic */ void a(h8 h8Var, ShakeReport shakeReport, List list, List list2, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            list = new ArrayList();
        }
        if ((i10 & 4) != 0) {
            list2 = null;
        }
        h8Var.a(shakeReport, list, list2);
    }

    private final List b(List list) {
        ArrayList arrayList = new ArrayList();
        if (list != null) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                Attachment attachment = (Attachment) it.next();
                if (!Intrinsics.areEqual(attachment.getEditingFile(), c(list)) && !Intrinsics.areEqual(attachment.getEditingFile(), e(list))) {
                    arrayList.add(new ShakeFile(attachment.getFileName(), attachment.getEditingFile()));
                }
            }
        }
        return arrayList;
    }

    private final String c(List list) {
        Object obj;
        if (list != null) {
            Iterator it = list.iterator();
            while (true) {
                if (!it.hasNext()) {
                    obj = null;
                    break;
                }
                obj = it.next();
                if (((Attachment) obj).isImage()) {
                    break;
                }
            }
            Attachment attachment = (Attachment) obj;
            if (attachment != null) {
                return attachment.getEditingFile();
            }
        }
        return null;
    }

    private final List d(List list) {
        List d7;
        y5 y5Var;
        ArrayList arrayList = new ArrayList();
        if (list != null) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                AbstractC2777p0 abstractC2777p0 = (AbstractC2777p0) it.next();
                if (Intrinsics.areEqual(abstractC2777p0.b(), ShakePicker.TYPE)) {
                    String str = null;
                    x5 x5Var = abstractC2777p0 instanceof x5 ? (x5) abstractC2777p0 : null;
                    if (x5Var != null && (d7 = x5Var.d()) != null && (y5Var = (y5) d7.get(x5Var.g())) != null) {
                        str = y5Var.e();
                    }
                    if (str != null) {
                        arrayList.add(str);
                    }
                }
            }
        }
        return arrayList;
    }

    private final String e(List list) {
        Object obj;
        if (list != null) {
            Iterator it = list.iterator();
            while (true) {
                if (!it.hasNext()) {
                    obj = null;
                    break;
                }
                obj = it.next();
                if (((Attachment) obj).isVideo()) {
                    break;
                }
            }
            Attachment attachment = (Attachment) obj;
            if (attachment != null) {
                return attachment.getEditingFile();
            }
        }
        return null;
    }

    public final void a(ShakeReport shakeReport, List list, List list2) {
        Intrinsics.d(shakeReport, "shakeReport");
        a(shakeReport);
        shakeReport.setCustomFields(a(list2));
        shakeReport.setLocalScreenshot(c(list));
        shakeReport.setLocalVideo(e(list));
        shakeReport.getLocalFiles().addAll(b(list));
        shakeReport.getTags().addAll(d(list2));
        this.f40621b.a(shakeReport, (i8) null);
    }

    private final List a(List list) {
        List d7;
        y5 y5Var;
        ArrayList arrayList = new ArrayList();
        if (list != null) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                AbstractC2777p0 abstractC2777p0 = (AbstractC2777p0) it.next();
                String b7 = abstractC2777p0.b();
                int hashCode = b7.hashCode();
                if (hashCode != -2109822408) {
                    if (hashCode != -988477298) {
                        if (hashCode != 96619420) {
                            if (hashCode == 110371416 && b7.equals("title")) {
                                e3 e3Var = abstractC2777p0 instanceof e3 ? (e3) abstractC2777p0 : null;
                                arrayList.add(new CustomField(e3Var != null ? e3Var.b() : null, e3Var != null ? e3Var.f() : null, e3Var != null ? e3Var.k() : null));
                            }
                        } else if (b7.equals("email")) {
                            e3 e3Var2 = abstractC2777p0 instanceof e3 ? (e3) abstractC2777p0 : null;
                            arrayList.add(new CustomField(e3Var2 != null ? e3Var2.b() : null, e3Var2 != null ? e3Var2.f() : null, e3Var2 != null ? e3Var2.k() : null));
                        }
                    } else if (b7.equals(ShakePicker.TYPE)) {
                        x5 x5Var = abstractC2777p0 instanceof x5 ? (x5) abstractC2777p0 : null;
                        String b8 = x5Var != null ? x5Var.b() : null;
                        String e10 = x5Var != null ? x5Var.e() : null;
                        if (x5Var != null && (d7 = x5Var.d()) != null && (y5Var = (y5) d7.get(x5Var.g())) != null) {
                            r5 = y5Var.d();
                        }
                        arrayList.add(new CustomField(b8, e10, r5));
                    }
                } else if (b7.equals(ShakeTextInput.TYPE)) {
                    e3 e3Var3 = abstractC2777p0 instanceof e3 ? (e3) abstractC2777p0 : null;
                    arrayList.add(new CustomField(e3Var3 != null ? e3Var3.b() : null, e3Var3 != null ? e3Var3.f() : null, e3Var3 != null ? e3Var3.k() : null));
                }
            }
        }
        return arrayList;
    }

    private final void a(ShakeReport shakeReport) {
        TouchEvent b7;
        ActivityHistory activityHistory;
        ActivityHistory activityHistory2;
        boolean isCrashReport = shakeReport.isCrashReport();
        if (isCrashReport) {
            TouchEvent a2 = this.f40620a.a();
            if (a2 == null || (activityHistory2 = shakeReport.getActivityHistory()) == null) {
                return;
            }
            activityHistory2.addTouchEvent(a2);
            return;
        }
        if (isCrashReport || (b7 = this.f40620a.b()) == null || (activityHistory = shakeReport.getActivityHistory()) == null) {
            return;
        }
        activityHistory.addTouchEvent(b7);
    }
}
