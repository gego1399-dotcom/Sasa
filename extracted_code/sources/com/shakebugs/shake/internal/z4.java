package com.shakebugs.shake.internal;

import B.C0133e0;
import M0.C0585d;
import android.app.Application;
import android.content.Context;
import android.net.Uri;
import androidx.lifecycle.AbstractC1327a;
import com.shakebugs.shake.R;
import com.shakebugs.shake.ShakeGlobalReportConfiguration;
import com.shakebugs.shake.form.ShakeAttachments;
import com.shakebugs.shake.form.ShakeEmail;
import com.shakebugs.shake.form.ShakeForm;
import com.shakebugs.shake.form.ShakeFormComponent;
import com.shakebugs.shake.form.ShakeInspectButton;
import com.shakebugs.shake.form.ShakePicker;
import com.shakebugs.shake.form.ShakePickerItem;
import com.shakebugs.shake.form.ShakeTextInput;
import com.shakebugs.shake.form.ShakeTitle;
import com.shakebugs.shake.internal.domain.models.Attachment;
import com.shakebugs.shake.internal.domain.models.CustomField;
import com.shakebugs.shake.internal.domain.models.ShakeReport;
import com.shakebugs.shake.report.ShakeSubmitListener;
import io.sentry.SentryReplayEvent;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Pair;
import kotlin.collections.CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* loaded from: classes4.dex */
public final class z4 extends AbstractC1327a {

    /* renamed from: a, reason: collision with root package name */
    private final ShakeReport f41483a;

    /* renamed from: b, reason: collision with root package name */
    private final ShakeForm f41484b;

    /* renamed from: c, reason: collision with root package name */
    private final h8 f41485c;

    /* renamed from: d, reason: collision with root package name */
    private final r f41486d;

    /* renamed from: e, reason: collision with root package name */
    private final u2 f41487e;

    /* renamed from: f, reason: collision with root package name */
    private final androidx.lifecycle.J f41488f;

    /* renamed from: g, reason: collision with root package name */
    private final q8 f41489g;

    /* renamed from: h, reason: collision with root package name */
    private final q8 f41490h;

    /* renamed from: i, reason: collision with root package name */
    private final q8 f41491i;

    /* renamed from: j, reason: collision with root package name */
    private final q8 f41492j;

    /* renamed from: k, reason: collision with root package name */
    private final androidx.lifecycle.J f41493k;

    /* renamed from: l, reason: collision with root package name */
    private final q8 f41494l;
    private final q8 m;
    private final q8 n;

    /* renamed from: o, reason: collision with root package name */
    private final q8 f41495o;

    /* renamed from: p, reason: collision with root package name */
    private final q8 f41496p;

    /* renamed from: q, reason: collision with root package name */
    private final q8 f41497q;

    /* renamed from: r, reason: collision with root package name */
    private final q8 f41498r;

    /* renamed from: s, reason: collision with root package name */
    private final androidx.lifecycle.J f41499s;

    /* renamed from: t, reason: collision with root package name */
    private final ArrayList f41500t;
    private final HashMap u;

    /* renamed from: v, reason: collision with root package name */
    private final HashMap f41501v;

    /* renamed from: w, reason: collision with root package name */
    private final HashMap f41502w;

    /* renamed from: x, reason: collision with root package name */
    private final HashMap f41503x;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public z4(Application application, ShakeReport shakeReport, ShakeForm shakeForm, h8 h8Var, r rVar, u2 u2Var) {
        super(application);
        Intrinsics.d(application, "application");
        Intrinsics.d(shakeReport, "shakeReport");
        Intrinsics.d(shakeForm, "shakeForm");
        this.f41483a = shakeReport;
        this.f41484b = shakeForm;
        this.f41485c = h8Var;
        this.f41486d = rVar;
        this.f41487e = u2Var;
        this.f41488f = new androidx.lifecycle.J();
        this.f41489g = new q8();
        this.f41490h = new q8();
        this.f41491i = new q8();
        this.f41492j = new q8();
        this.f41493k = new q8();
        this.f41494l = new q8();
        this.m = new q8();
        this.n = new q8();
        this.f41495o = new q8();
        this.f41496p = new q8();
        this.f41497q = new q8();
        this.f41498r = new q8();
        this.f41499s = new androidx.lifecycle.J();
        this.f41500t = new ArrayList();
        this.u = new HashMap();
        this.f41501v = new HashMap();
        this.f41502w = new HashMap();
        this.f41503x = new HashMap();
        a();
        w();
        r();
    }

    private final void r() {
        dl.J.x(androidx.lifecycle.g0.e(this), null, null, new C0133e0(this, null, 27), 3);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void s() {
        d4.a("File attach pressed");
        if (this.f41500t.size() < 10) {
            this.f41489g.setValue(Boolean.TRUE);
        } else {
            d4.c("File number limit reached.");
            this.f41495o.setValue(Boolean.TRUE);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void t() {
        d4.a("Inspect button pressed");
        this.f41494l.setValue(Boolean.TRUE);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void u() {
        this.m.setValue(Boolean.TRUE);
    }

    public final q8 e() {
        return this.f41491i;
    }

    public final q8 f() {
        return this.f41494l;
    }

    public final q8 g() {
        return this.m;
    }

    public final q8 h() {
        return this.f41492j;
    }

    public final androidx.lifecycle.J i() {
        return this.f41493k;
    }

    public final q8 j() {
        return this.f41490h;
    }

    public final androidx.lifecycle.J k() {
        return this.f41499s;
    }

    public final ShakeReport l() {
        return this.f41483a;
    }

    public final androidx.lifecycle.J m() {
        return this.f41488f;
    }

    public final q8 n() {
        return this.f41496p;
    }

    public final q8 o() {
        return this.n;
    }

    public final q8 p() {
        return this.f41495o;
    }

    public final q8 q() {
        return this.f41497q;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void v() {
        Map map;
        ShakeSubmitListener shakeSubmitListener;
        int collectionSizeOrDefault;
        d4.a("Send button pressed");
        this.f41483a.setUserReported(true);
        h8 h8Var = this.f41485c;
        if (h8Var != null) {
            ShakeReport shakeReport = this.f41483a;
            ArrayList arrayList = this.f41500t;
            j8 j8Var = (j8) this.f41488f.getValue();
            h8Var.a(shakeReport, arrayList, j8Var != null ? j8Var.a() : null);
        }
        String str = this.f41483a.isCrashReport() ? "crash" : "feedback";
        List<CustomField> customFields = this.f41483a.getCustomFields();
        if (customFields != null) {
            collectionSizeOrDefault = CollectionsKt__IterablesKt.collectionSizeOrDefault(customFields, 10);
            int l10 = kotlin.collections.z.l(collectionSizeOrDefault);
            if (l10 < 16) {
                l10 = 16;
            }
            map = new LinkedHashMap(l10);
            for (CustomField customField : customFields) {
                String label = customField.getLabel();
                String str2 = "";
                if (label == null) {
                    label = "";
                }
                String value = customField.getValue();
                if (value != null) {
                    str2 = value;
                }
                Pair pair = new Pair(label, str2);
                map.put(pair.getFirst(), pair.getSecond());
            }
        } else {
            map = kotlin.collections.t.f50853a;
        }
        ShakeGlobalReportConfiguration e10 = AbstractC2792t0.e();
        if (e10 != null && (shakeSubmitListener = e10.getShakeSubmitListener()) != 0) {
            shakeSubmitListener.onShakeSubmit(str, map);
        }
        this.f41498r.setValue(Boolean.TRUE);
    }

    public final void w() {
        if (a6.a(getApplication(), "is_drawing_prompt_shown")) {
            return;
        }
        a6.a((Context) getApplication(), "is_drawing_prompt_shown", true);
        this.f41496p.setValue(Boolean.TRUE);
    }

    public final ArrayList b() {
        return this.f41500t;
    }

    public final q8 c() {
        return this.f41498r;
    }

    public final q8 d() {
        return this.f41489g;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void c(int i10) {
        d4.a("Other attachment pressed: " + i10);
        this.f41492j.setValue(this.f41500t.get(i10));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void d(int i10) {
        d4.a("Video attachment pressed: " + i10);
        this.f41490h.setValue(this.f41500t.get(i10));
    }

    public final void b(String path) {
        Attachment c2;
        Intrinsics.d(path, "path");
        ArrayList arrayList = this.f41500t;
        if (arrayList == null || !arrayList.isEmpty()) {
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                if (Intrinsics.areEqual(((Attachment) it.next()).getOriginalFile(), path)) {
                    return;
                }
            }
        }
        d4.a("Adding video attachment: ".concat(path));
        r rVar = this.f41486d;
        if (rVar == null || (c2 = rVar.c(path)) == null) {
            return;
        }
        this.f41500t.add(c2);
        a();
    }

    public final void a() {
        int collectionSizeOrDefault;
        j8 j8Var;
        z4 z4Var = this;
        Integer num = 1;
        j8 j8Var2 = new j8();
        j8Var2.a().add(new v2(Integer.valueOf(R.string.shake_sdk_new_ticket_title), null, 0, null, 14, null));
        for (ShakeFormComponent shakeFormComponent : z4Var.f41484b.getComponents()) {
            if (shakeFormComponent instanceof ShakeTitle) {
                Object obj = z4Var.u.get(Integer.valueOf(shakeFormComponent.getId()));
                String str = (String) (obj != null ? obj : null);
                int id2 = shakeFormComponent.getId();
                ShakeTitle shakeTitle = (ShakeTitle) shakeFormComponent;
                String key = shakeTitle.getKey();
                String labelValue = shakeTitle.getLabelValue();
                Integer label = shakeTitle.getLabel();
                if (str == null) {
                    str = shakeTitle.getInitialValue();
                }
                e3 e3Var = new e3(key, label, labelValue, str, false, num, null, 147457, null, shakeTitle.getRequired(), null, null, null, id2, shakeFormComponent.getType(), 7504, null);
                e3Var.a(new T2(z4Var, e3Var, 0));
                j8Var2.a().add(e3Var);
                j8Var2.a().add(new pa(null, false, 0, 7, null));
            } else if (shakeFormComponent instanceof ShakeTextInput) {
                Object obj2 = z4Var.u.get(Integer.valueOf(shakeFormComponent.getId()));
                String str2 = (String) (obj2 != null ? obj2 : null);
                int id3 = shakeFormComponent.getId();
                ShakeTextInput shakeTextInput = (ShakeTextInput) shakeFormComponent;
                String key2 = shakeTextInput.getKey();
                String labelValue2 = shakeTextInput.getLabelValue();
                Integer label2 = shakeTextInput.getLabel();
                if (str2 == null) {
                    str2 = shakeTextInput.getInitialValue();
                }
                e3 e3Var2 = new e3(key2, label2, labelValue2, str2, false, num, null, 147457, null, shakeTextInput.getRequired(), null, null, null, id3, shakeFormComponent.getType(), 7504, null);
                e3Var2.a(new T2(z4Var, e3Var2, 1));
                j8Var2.a().add(e3Var2);
                j8Var2.a().add(new pa(null, false, 0, 7, null));
            } else if (shakeFormComponent instanceof ShakeEmail) {
                Object obj3 = z4Var.u.get(Integer.valueOf(shakeFormComponent.getId()));
                String str3 = (String) (obj3 != null ? obj3 : null);
                int id4 = shakeFormComponent.getId();
                ShakeEmail shakeEmail = (ShakeEmail) shakeFormComponent;
                String key3 = shakeEmail.getKey();
                String labelValue3 = shakeEmail.getLabelValue();
                Integer label3 = shakeEmail.getLabel();
                if (str3 == null) {
                    str3 = shakeEmail.getInitialValue();
                }
                Integer num2 = num;
                e3 e3Var3 = new e3(key3, label3, labelValue3, str3, false, null, num2, 32, null, shakeEmail.getRequired(), null, new O2(1, ra.f41079a, ra.class, "isEmail", "isEmail(Ljava/lang/CharSequence;)Z", 0, 9), null, id4, shakeFormComponent.getType(), 5424, null);
                num = num2;
                e3Var3.a(new T2(z4Var, e3Var3, 2));
                e3Var3.b(new T2(z4Var, e3Var3, 3));
                Object obj4 = z4Var.f41501v.get(Integer.valueOf(e3Var3.a()));
                if (obj4 == null) {
                    obj4 = Boolean.TRUE;
                }
                pa paVar = new pa(Integer.valueOf(R.string.shake_sdk_new_ticket_email_error), !((Boolean) obj4).booleanValue(), e3Var3.a());
                j8Var2.a().add(e3Var3);
                j8Var2.a().add(paVar);
            } else if (shakeFormComponent instanceof ShakePicker) {
                ShakePicker shakePicker = (ShakePicker) shakeFormComponent;
                List<ShakePickerItem> items = shakePicker.getItems();
                collectionSizeOrDefault = CollectionsKt__IterablesKt.collectionSizeOrDefault(items, 10);
                ArrayList arrayList = new ArrayList(collectionSizeOrDefault);
                int i10 = 0;
                for (Object obj5 : items) {
                    int i11 = i10 + 1;
                    if (i10 < 0) {
                        CollectionsKt.throwIndexOverflow();
                    }
                    ShakePickerItem shakePickerItem = (ShakePickerItem) obj5;
                    arrayList.add(new y5(i10, shakePickerItem.getIcon(), shakePickerItem.getIconValue(), shakePickerItem.getKey(), shakePickerItem.getText(), shakePickerItem.getTextValue(), shakePickerItem.getTag()));
                    i10 = i11;
                }
                List G02 = CollectionsKt.G0(arrayList);
                int id5 = shakeFormComponent.getId();
                String key4 = shakePicker.getKey();
                String labelValue4 = shakePicker.getLabelValue();
                Integer label4 = shakePicker.getLabel();
                Object obj6 = z4Var.f41502w.get(Integer.valueOf(shakeFormComponent.getId()));
                if (obj6 == null) {
                    obj6 = 0;
                }
                x5 x5Var = new x5(key4, labelValue4, label4, G02, ((Number) obj6).intValue(), null, id5, shakeFormComponent.getType(), 32, null);
                x5Var.a(new C0585d(26, z4Var, x5Var));
                j8Var2.a().add(x5Var);
            } else {
                if (shakeFormComponent instanceof ShakeInspectButton) {
                    j8Var = j8Var2;
                    j8Var.a().add(new l5(R.string.shake_sdk_new_ticket_button_inspect, new D.I(0, z4Var, z4.class, "onInspectPressed", "onInspectPressed()V", 0, 13), shakeFormComponent.getId(), shakeFormComponent.getType()));
                } else {
                    j8Var = j8Var2;
                    if (shakeFormComponent instanceof ShakeAttachments) {
                        int id6 = shakeFormComponent.getId();
                        List a2 = z4Var.a(z4Var.f41500t);
                        int i12 = 0;
                        D.I i13 = new D.I(0, z4Var, z4.class, "onFileAttachPressed", "onFileAttachPressed()V", i12, 12);
                        int i14 = 1;
                        z4Var = this;
                        j8Var.a().add(new C2735e2(a2, i13, new O2(i14, z4Var, z4.class, "onFileRemovePressed", "onFileRemovePressed(I)V", i12, 5), new O2(i14, z4Var, z4.class, "onVideoAttachmentPressed", "onVideoAttachmentPressed(I)V", i12, 6), new O2(i14, z4Var, z4.class, "onImageAttachmentPressed", "onImageAttachmentPressed(I)V", i12, 7), new O2(i14, z4Var, z4.class, "onOtherAttachmentPressed", "onOtherAttachmentPressed(I)V", i12, 8), id6, shakeFormComponent.getType()));
                    } else {
                        z4Var = this;
                    }
                }
                j8Var2 = j8Var;
            }
        }
        j8 j8Var3 = j8Var2;
        j8Var3.a().add(new f4(R.string.shake_sdk_logo_text, R.drawable.shake_sdk_ic_logo_small, new D.I(0, this, z4.class, "onLogoPressed", "onLogoPressed()V", 0, 14), 0, null, 24, null));
        this.f41488f.setValue(j8Var3);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void b(int i10) {
        d4.a("Image attachment pressed: " + i10);
        this.f41491i.setValue(this.f41500t.get(i10));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void a(e3 e3Var, String str) {
        Function1 p10;
        Function1 p11;
        this.u.put(Integer.valueOf(e3Var.a()), str);
        this.f41503x.put(Integer.valueOf(e3Var.a()), Boolean.valueOf(!e3Var.j() ? !(StringsKt.G1(str) || (p10 = e3Var.p()) == null || ((Boolean) p10.invoke(str)).booleanValue()) : !(!StringsKt.G1(str) && ((p11 = e3Var.p()) == null || ((Boolean) p11.invoke(str)).booleanValue()))));
        this.f41499s.setValue(Boolean.valueOf(!this.f41503x.containsValue(Boolean.FALSE)));
        a();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void a(e3 e3Var, boolean z5) {
        this.f41501v.put(Integer.valueOf(e3Var.a()), Boolean.valueOf(z5));
        a();
    }

    public final void a(x5 picker, int i10) {
        Intrinsics.d(picker, "picker");
        d4.a("Picker item selected");
        this.f41502w.put(Integer.valueOf(picker.a()), Integer.valueOf(i10));
        a();
    }

    public final void a(String path) {
        Attachment a2;
        Intrinsics.d(path, "path");
        ArrayList arrayList = this.f41500t;
        if (arrayList == null || !arrayList.isEmpty()) {
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                if (Intrinsics.areEqual(((Attachment) it.next()).getOriginalFile(), path)) {
                    return;
                }
            }
        }
        d4.a("Adding screenshot attachment: ".concat(path));
        r rVar = this.f41486d;
        if (rVar == null || (a2 = rVar.a(path)) == null) {
            return;
        }
        this.f41500t.add(a2);
        a();
    }

    public final void a(Uri uri) {
        Attachment a2;
        Intrinsics.d(uri, "uri");
        Application application = getApplication();
        Intrinsics.c(application, "getApplication()");
        long b7 = C2723b2.b(application, uri);
        if (b7 >= SentryReplayEvent.REPLAY_VIDEO_MAX_SIZE) {
            d4.c("File size is too large.");
            this.n.setValue(Long.valueOf(b7));
            return;
        }
        d4.a("Adding other attachment: " + uri);
        r rVar = this.f41486d;
        if (rVar == null || (a2 = rVar.a(uri)) == null) {
            return;
        }
        this.f41500t.add(a2);
        a();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void a(int i10) {
        d4.a("File removed pressed: " + i10);
        this.f41500t.remove(i10);
        a();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void a(x5 x5Var) {
        d4.a("Picker pressed");
        this.f41493k.setValue(x5Var);
    }

    private final List a(List list) {
        int collectionSizeOrDefault;
        collectionSizeOrDefault = CollectionsKt__IterablesKt.collectionSizeOrDefault(list, 10);
        ArrayList arrayList = new ArrayList(collectionSizeOrDefault);
        Iterator it = list.iterator();
        while (it.hasNext()) {
            Attachment attachment = (Attachment) it.next();
            Object c2747h2 = new C2747h2(null, 0, 3, null);
            if (attachment.isVideo()) {
                c2747h2 = new C2771n2(attachment.getId(), Attachment.copy$default(attachment, null, null, null, null, null, null, null, null, 255, null), 0, 4, null);
            }
            if (attachment.isImage()) {
                c2747h2 = new C2739f2(attachment.getId(), Attachment.copy$default(attachment, null, null, null, null, null, null, null, null, 255, null), 0, 4, null);
            }
            if (attachment.isOther()) {
                c2747h2 = new C2759k2(attachment.getId(), Attachment.copy$default(attachment, null, null, null, null, null, null, null, null, 255, null), 0, 4, null);
            }
            arrayList.add(c2747h2);
        }
        ArrayList I02 = CollectionsKt.I0(arrayList);
        I02.add(new C2727c2(null, 0, 3, null));
        return I02;
    }
}
