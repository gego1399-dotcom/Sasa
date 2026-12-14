package dk;

import Qk.AbstractC0744z;
import Qk.X;
import ak.C1195n;
import ak.InterfaceC1191j;
import ak.InterfaceC1200s;
import ak.InterfaceC1201t;
import bk.InterfaceC1536h;
import com.google.android.material.button.MaterialButton;
import com.huawei.hms.adapter.internal.AvailableCode;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.oppwa.mobile.connect.BuildConfig;
import java.util.LinkedHashMap;
import java.util.List;
import zk.C5435f;

/* renamed from: dk.s, reason: case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C3022s implements InterfaceC1200s {

    /* renamed from: a, reason: collision with root package name */
    public X f42862a;

    /* renamed from: b, reason: collision with root package name */
    public InterfaceC1191j f42863b;

    /* renamed from: c, reason: collision with root package name */
    public int f42864c;

    /* renamed from: d, reason: collision with root package name */
    public C1195n f42865d;

    /* renamed from: e, reason: collision with root package name */
    public InterfaceC1201t f42866e;

    /* renamed from: f, reason: collision with root package name */
    public int f42867f;

    /* renamed from: g, reason: collision with root package name */
    public List f42868g;

    /* renamed from: h, reason: collision with root package name */
    public final List f42869h;

    /* renamed from: i, reason: collision with root package name */
    public u f42870i;

    /* renamed from: j, reason: collision with root package name */
    public u f42871j;

    /* renamed from: k, reason: collision with root package name */
    public AbstractC0744z f42872k;

    /* renamed from: l, reason: collision with root package name */
    public C5435f f42873l;
    public boolean m;
    public boolean n;

    /* renamed from: o, reason: collision with root package name */
    public boolean f42874o;

    /* renamed from: p, reason: collision with root package name */
    public boolean f42875p;

    /* renamed from: q, reason: collision with root package name */
    public boolean f42876q;

    /* renamed from: r, reason: collision with root package name */
    public List f42877r;

    /* renamed from: s, reason: collision with root package name */
    public InterfaceC1536h f42878s;

    /* renamed from: t, reason: collision with root package name */
    public boolean f42879t;
    public final LinkedHashMap u;

    /* renamed from: v, reason: collision with root package name */
    public Boolean f42880v;

    /* renamed from: w, reason: collision with root package name */
    public boolean f42881w;

    /* renamed from: x, reason: collision with root package name */
    public final /* synthetic */ AbstractC3023t f42882x;

    public C3022s(AbstractC3023t abstractC3023t, X x10, InterfaceC1191j interfaceC1191j, int i10, C1195n c1195n, int i11, List list, List list2, u uVar, AbstractC0744z abstractC0744z) {
        if (x10 == null) {
            a(0);
            throw null;
        }
        if (interfaceC1191j == null) {
            a(1);
            throw null;
        }
        if (i10 == 0) {
            a(2);
            throw null;
        }
        if (c1195n == null) {
            a(3);
            throw null;
        }
        if (i11 == 0) {
            a(4);
            throw null;
        }
        if (list == null) {
            a(5);
            throw null;
        }
        if (list2 == null) {
            a(6);
            throw null;
        }
        if (abstractC0744z == null) {
            a(7);
            throw null;
        }
        this.f42882x = abstractC3023t;
        this.f42866e = null;
        this.f42871j = abstractC3023t.f42891j;
        this.m = true;
        this.n = false;
        this.f42874o = false;
        this.f42875p = false;
        this.f42876q = abstractC3023t.f42898s;
        this.f42877r = null;
        this.f42878s = null;
        this.f42879t = abstractC3023t.f42899t;
        this.u = new LinkedHashMap();
        this.f42880v = null;
        this.f42881w = false;
        this.f42862a = x10;
        this.f42863b = interfaceC1191j;
        this.f42864c = i10;
        this.f42865d = c1195n;
        this.f42867f = i11;
        this.f42868g = list;
        this.f42869h = list2;
        this.f42870i = uVar;
        this.f42872k = abstractC0744z;
        this.f42873l = null;
    }

    public static /* synthetic */ void a(int i10) {
        String str;
        int i11;
        switch (i10) {
            case 9:
            case 11:
            case 13:
            case 15:
            case 16:
            case 18:
            case 20:
            case 22:
            case BuildConfig.MIN_SDK_VERSION /* 24 */:
            case AvailableCode.ERROR_NO_ACTIVITY /* 26 */:
            case AvailableCode.USER_IGNORE_PREVIOUS_POPUP /* 27 */:
            case AvailableCode.APP_IS_BACKGROUND_OR_LOCKED /* 28 */:
            case AvailableCode.HMS_IS_SPOOF /* 29 */:
            case AvailableCode.USER_ALREADY_KNOWS_SERVICE_UNAVAILABLE /* 30 */:
            case AvailableCode.CURRENT_SHOWING_SERVICE_UNAVAILABLE /* 31 */:
            case MaterialButton.ICON_GRAVITY_TEXT_TOP /* 32 */:
            case BuildConfig.TARGET_SDK_VERSION /* 33 */:
            case 34:
            case 36:
            case 38:
            case 40:
            case 41:
            case 42:
                str = "@NotNull method %s.%s must not return null";
                break;
            case 10:
            case 12:
            case 14:
            case 17:
            case 19:
            case 21:
            case 23:
            case AvailableCode.ERROR_ON_ACTIVITY_RESULT /* 25 */:
            case 35:
            case 37:
            case 39:
            default:
                str = "Argument for @NotNull parameter '%s' of %s.%s must not be null";
                break;
        }
        switch (i10) {
            case 9:
            case 11:
            case 13:
            case 15:
            case 16:
            case 18:
            case 20:
            case 22:
            case BuildConfig.MIN_SDK_VERSION /* 24 */:
            case AvailableCode.ERROR_NO_ACTIVITY /* 26 */:
            case AvailableCode.USER_IGNORE_PREVIOUS_POPUP /* 27 */:
            case AvailableCode.APP_IS_BACKGROUND_OR_LOCKED /* 28 */:
            case AvailableCode.HMS_IS_SPOOF /* 29 */:
            case AvailableCode.USER_ALREADY_KNOWS_SERVICE_UNAVAILABLE /* 30 */:
            case AvailableCode.CURRENT_SHOWING_SERVICE_UNAVAILABLE /* 31 */:
            case MaterialButton.ICON_GRAVITY_TEXT_TOP /* 32 */:
            case BuildConfig.TARGET_SDK_VERSION /* 33 */:
            case 34:
            case 36:
            case 38:
            case 40:
            case 41:
            case 42:
                i11 = 2;
                break;
            case 10:
            case 12:
            case 14:
            case 17:
            case 19:
            case 21:
            case 23:
            case AvailableCode.ERROR_ON_ACTIVITY_RESULT /* 25 */:
            case 35:
            case 37:
            case 39:
            default:
                i11 = 3;
                break;
        }
        Object[] objArr = new Object[i11];
        switch (i10) {
            case 1:
                objArr[0] = "newOwner";
                break;
            case 2:
                objArr[0] = "newModality";
                break;
            case 3:
                objArr[0] = "newVisibility";
                break;
            case 4:
            case 14:
                objArr[0] = "kind";
                break;
            case 5:
                objArr[0] = "newValueParameterDescriptors";
                break;
            case 6:
                objArr[0] = "newContextReceiverParameters";
                break;
            case 7:
                objArr[0] = "newReturnType";
                break;
            case 8:
                objArr[0] = "owner";
                break;
            case 9:
            case 11:
            case 13:
            case 15:
            case 16:
            case 18:
            case 20:
            case 22:
            case BuildConfig.MIN_SDK_VERSION /* 24 */:
            case AvailableCode.ERROR_NO_ACTIVITY /* 26 */:
            case AvailableCode.USER_IGNORE_PREVIOUS_POPUP /* 27 */:
            case AvailableCode.APP_IS_BACKGROUND_OR_LOCKED /* 28 */:
            case AvailableCode.HMS_IS_SPOOF /* 29 */:
            case AvailableCode.USER_ALREADY_KNOWS_SERVICE_UNAVAILABLE /* 30 */:
            case AvailableCode.CURRENT_SHOWING_SERVICE_UNAVAILABLE /* 31 */:
            case MaterialButton.ICON_GRAVITY_TEXT_TOP /* 32 */:
            case BuildConfig.TARGET_SDK_VERSION /* 33 */:
            case 34:
            case 36:
            case 38:
            case 40:
            case 41:
            case 42:
                objArr[0] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/FunctionDescriptorImpl$CopyConfiguration";
                break;
            case 10:
                objArr[0] = "modality";
                break;
            case 12:
                objArr[0] = RemoteMessageConst.Notification.VISIBILITY;
                break;
            case 17:
                objArr[0] = "name";
                break;
            case 19:
            case 21:
                objArr[0] = "parameters";
                break;
            case 23:
                objArr[0] = "type";
                break;
            case AvailableCode.ERROR_ON_ACTIVITY_RESULT /* 25 */:
                objArr[0] = "contextReceiverParameters";
                break;
            case 35:
                objArr[0] = "additionalAnnotations";
                break;
            case 37:
            default:
                objArr[0] = "substitution";
                break;
            case 39:
                objArr[0] = "userDataKey";
                break;
        }
        switch (i10) {
            case 9:
                objArr[1] = "setOwner";
                break;
            case 10:
            case 12:
            case 14:
            case 17:
            case 19:
            case 21:
            case 23:
            case AvailableCode.ERROR_ON_ACTIVITY_RESULT /* 25 */:
            case 35:
            case 37:
            case 39:
            default:
                objArr[1] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/FunctionDescriptorImpl$CopyConfiguration";
                break;
            case 11:
                objArr[1] = "setModality";
                break;
            case 13:
                objArr[1] = "setVisibility";
                break;
            case 15:
                objArr[1] = "setKind";
                break;
            case 16:
                objArr[1] = "setCopyOverrides";
                break;
            case 18:
                objArr[1] = "setName";
                break;
            case 20:
                objArr[1] = "setValueParameters";
                break;
            case 22:
                objArr[1] = "setTypeParameters";
                break;
            case BuildConfig.MIN_SDK_VERSION /* 24 */:
                objArr[1] = "setReturnType";
                break;
            case AvailableCode.ERROR_NO_ACTIVITY /* 26 */:
                objArr[1] = "setContextReceiverParameters";
                break;
            case AvailableCode.USER_IGNORE_PREVIOUS_POPUP /* 27 */:
                objArr[1] = "setExtensionReceiverParameter";
                break;
            case AvailableCode.APP_IS_BACKGROUND_OR_LOCKED /* 28 */:
                objArr[1] = "setDispatchReceiverParameter";
                break;
            case AvailableCode.HMS_IS_SPOOF /* 29 */:
                objArr[1] = "setOriginal";
                break;
            case AvailableCode.USER_ALREADY_KNOWS_SERVICE_UNAVAILABLE /* 30 */:
                objArr[1] = "setSignatureChange";
                break;
            case AvailableCode.CURRENT_SHOWING_SERVICE_UNAVAILABLE /* 31 */:
                objArr[1] = "setPreserveSourceElement";
                break;
            case MaterialButton.ICON_GRAVITY_TEXT_TOP /* 32 */:
                objArr[1] = "setDropOriginalInContainingParts";
                break;
            case BuildConfig.TARGET_SDK_VERSION /* 33 */:
                objArr[1] = "setHiddenToOvercomeSignatureClash";
                break;
            case 34:
                objArr[1] = "setHiddenForResolutionEverywhereBesideSupercalls";
                break;
            case 36:
                objArr[1] = "setAdditionalAnnotations";
                break;
            case 38:
                objArr[1] = "setSubstitution";
                break;
            case 40:
                objArr[1] = "putUserData";
                break;
            case 41:
                objArr[1] = "getSubstitution";
                break;
            case 42:
                objArr[1] = "setJustForTypeSubstitution";
                break;
        }
        switch (i10) {
            case 8:
                objArr[2] = "setOwner";
                break;
            case 9:
            case 11:
            case 13:
            case 15:
            case 16:
            case 18:
            case 20:
            case 22:
            case BuildConfig.MIN_SDK_VERSION /* 24 */:
            case AvailableCode.ERROR_NO_ACTIVITY /* 26 */:
            case AvailableCode.USER_IGNORE_PREVIOUS_POPUP /* 27 */:
            case AvailableCode.APP_IS_BACKGROUND_OR_LOCKED /* 28 */:
            case AvailableCode.HMS_IS_SPOOF /* 29 */:
            case AvailableCode.USER_ALREADY_KNOWS_SERVICE_UNAVAILABLE /* 30 */:
            case AvailableCode.CURRENT_SHOWING_SERVICE_UNAVAILABLE /* 31 */:
            case MaterialButton.ICON_GRAVITY_TEXT_TOP /* 32 */:
            case BuildConfig.TARGET_SDK_VERSION /* 33 */:
            case 34:
            case 36:
            case 38:
            case 40:
            case 41:
            case 42:
                break;
            case 10:
                objArr[2] = "setModality";
                break;
            case 12:
                objArr[2] = "setVisibility";
                break;
            case 14:
                objArr[2] = "setKind";
                break;
            case 17:
                objArr[2] = "setName";
                break;
            case 19:
                objArr[2] = "setValueParameters";
                break;
            case 21:
                objArr[2] = "setTypeParameters";
                break;
            case 23:
                objArr[2] = "setReturnType";
                break;
            case AvailableCode.ERROR_ON_ACTIVITY_RESULT /* 25 */:
                objArr[2] = "setContextReceiverParameters";
                break;
            case 35:
                objArr[2] = "setAdditionalAnnotations";
                break;
            case 37:
                objArr[2] = "setSubstitution";
                break;
            case 39:
                objArr[2] = "putUserData";
                break;
            default:
                objArr[2] = "<init>";
                break;
        }
        String format = String.format(str, objArr);
        switch (i10) {
            case 9:
            case 11:
            case 13:
            case 15:
            case 16:
            case 18:
            case 20:
            case 22:
            case BuildConfig.MIN_SDK_VERSION /* 24 */:
            case AvailableCode.ERROR_NO_ACTIVITY /* 26 */:
            case AvailableCode.USER_IGNORE_PREVIOUS_POPUP /* 27 */:
            case AvailableCode.APP_IS_BACKGROUND_OR_LOCKED /* 28 */:
            case AvailableCode.HMS_IS_SPOOF /* 29 */:
            case AvailableCode.USER_ALREADY_KNOWS_SERVICE_UNAVAILABLE /* 30 */:
            case AvailableCode.CURRENT_SHOWING_SERVICE_UNAVAILABLE /* 31 */:
            case MaterialButton.ICON_GRAVITY_TEXT_TOP /* 32 */:
            case BuildConfig.TARGET_SDK_VERSION /* 33 */:
            case 34:
            case 36:
            case 38:
            case 40:
            case 41:
            case 42:
                throw new IllegalStateException(format);
            case 10:
            case 12:
            case 14:
            case 17:
            case 19:
            case 21:
            case 23:
            case AvailableCode.ERROR_ON_ACTIVITY_RESULT /* 25 */:
            case 35:
            case 37:
            case 39:
            default:
                throw new IllegalArgumentException(format);
        }
    }

    @Override // ak.InterfaceC1200s
    public final InterfaceC1200s B() {
        this.f42874o = true;
        return this;
    }

    @Override // ak.InterfaceC1200s
    public final InterfaceC1200s C() {
        this.u.put(lk.e.f51529G, Boolean.TRUE);
        return this;
    }

    @Override // ak.InterfaceC1200s
    public final InterfaceC1200s E(List list) {
        if (list != null) {
            this.f42877r = list;
            return this;
        }
        a(21);
        throw null;
    }

    @Override // ak.InterfaceC1200s
    public final InterfaceC1200s F(AbstractC0744z abstractC0744z) {
        if (abstractC0744z != null) {
            this.f42872k = abstractC0744z;
            return this;
        }
        a(23);
        throw null;
    }

    @Override // ak.InterfaceC1200s
    public final InterfaceC1200s J() {
        this.n = true;
        return this;
    }

    @Override // ak.InterfaceC1200s
    public final InterfaceC1201t build() {
        return this.f42882x.g3(this);
    }

    @Override // ak.InterfaceC1200s
    public final InterfaceC1200s d(C1195n c1195n) {
        if (c1195n != null) {
            this.f42865d = c1195n;
            return this;
        }
        a(12);
        throw null;
    }

    @Override // ak.InterfaceC1200s
    public final InterfaceC1200s g(List list) {
        if (list != null) {
            this.f42868g = list;
            return this;
        }
        a(19);
        throw null;
    }

    @Override // ak.InterfaceC1200s
    public final InterfaceC1200s j(int i10) {
        if (i10 != 0) {
            this.f42867f = i10;
            return this;
        }
        a(14);
        throw null;
    }

    @Override // ak.InterfaceC1200s
    public final InterfaceC1200s k() {
        this.f42879t = true;
        return this;
    }

    @Override // ak.InterfaceC1200s
    public final InterfaceC1200s l() {
        this.m = false;
        return this;
    }

    @Override // ak.InterfaceC1200s
    public final InterfaceC1200s n(u uVar) {
        this.f42871j = uVar;
        return this;
    }

    @Override // ak.InterfaceC1200s
    public final InterfaceC1200s q() {
        this.f42876q = true;
        return this;
    }

    @Override // ak.InterfaceC1200s
    public final InterfaceC1200s s(InterfaceC1191j interfaceC1191j) {
        if (interfaceC1191j != null) {
            this.f42863b = interfaceC1191j;
            return this;
        }
        a(8);
        throw null;
    }

    @Override // ak.InterfaceC1200s
    public final InterfaceC1200s u(int i10) {
        if (i10 != 0) {
            this.f42864c = i10;
            return this;
        }
        a(10);
        throw null;
    }

    @Override // ak.InterfaceC1200s
    public final InterfaceC1200s x(InterfaceC1536h interfaceC1536h) {
        if (interfaceC1536h != null) {
            this.f42878s = interfaceC1536h;
            return this;
        }
        a(35);
        throw null;
    }

    @Override // ak.InterfaceC1200s
    public final InterfaceC1200s z(C5435f c5435f) {
        if (c5435f != null) {
            this.f42873l = c5435f;
            return this;
        }
        a(17);
        throw null;
    }
}
