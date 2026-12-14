package T0;

import android.os.Looper;
import android.view.Choreographer;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import com.huawei.hms.adapter.internal.AvailableCode;
import com.oppwa.mobile.connect.BuildConfig;
import kl.C4061e;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* loaded from: classes3.dex */
public final class O extends Lambda implements Function0 {

    /* renamed from: A, reason: collision with root package name */
    public static final O f15269A;

    /* renamed from: B, reason: collision with root package name */
    public static final O f15270B;

    /* renamed from: C, reason: collision with root package name */
    public static final O f15271C;

    /* renamed from: D, reason: collision with root package name */
    public static final O f15272D;

    /* renamed from: E, reason: collision with root package name */
    public static final O f15273E;

    /* renamed from: F, reason: collision with root package name */
    public static final O f15274F;

    /* renamed from: d, reason: collision with root package name */
    public static final O f15275d;

    /* renamed from: e, reason: collision with root package name */
    public static final O f15276e;

    /* renamed from: f, reason: collision with root package name */
    public static final O f15277f;

    /* renamed from: g, reason: collision with root package name */
    public static final O f15278g;

    /* renamed from: h, reason: collision with root package name */
    public static final O f15279h;

    /* renamed from: i, reason: collision with root package name */
    public static final O f15280i;

    /* renamed from: j, reason: collision with root package name */
    public static final O f15281j;

    /* renamed from: k, reason: collision with root package name */
    public static final O f15282k;

    /* renamed from: l, reason: collision with root package name */
    public static final O f15283l;
    public static final O m;
    public static final O n;

    /* renamed from: o, reason: collision with root package name */
    public static final O f15284o;

    /* renamed from: p, reason: collision with root package name */
    public static final O f15285p;

    /* renamed from: q, reason: collision with root package name */
    public static final O f15286q;

    /* renamed from: r, reason: collision with root package name */
    public static final O f15287r;

    /* renamed from: s, reason: collision with root package name */
    public static final O f15288s;

    /* renamed from: t, reason: collision with root package name */
    public static final O f15289t;
    public static final O u;

    /* renamed from: v, reason: collision with root package name */
    public static final O f15290v;

    /* renamed from: w, reason: collision with root package name */
    public static final O f15291w;

    /* renamed from: x, reason: collision with root package name */
    public static final O f15292x;

    /* renamed from: y, reason: collision with root package name */
    public static final O f15293y;

    /* renamed from: z, reason: collision with root package name */
    public static final O f15294z;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ int f15295c;

    static {
        int i10 = 0;
        f15275d = new O(i10, 0);
        f15276e = new O(i10, 1);
        f15277f = new O(i10, 2);
        f15278g = new O(i10, 3);
        f15279h = new O(i10, 4);
        f15280i = new O(i10, 5);
        f15281j = new O(i10, 6);
        f15282k = new O(i10, 7);
        f15283l = new O(i10, 8);
        m = new O(i10, 9);
        n = new O(i10, 10);
        f15284o = new O(i10, 11);
        f15285p = new O(i10, 12);
        f15286q = new O(i10, 13);
        f15287r = new O(i10, 14);
        f15288s = new O(i10, 15);
        f15289t = new O(i10, 16);
        u = new O(i10, 17);
        f15290v = new O(i10, 18);
        f15291w = new O(i10, 19);
        f15292x = new O(i10, 20);
        f15293y = new O(i10, 21);
        f15294z = new O(i10, 22);
        f15269A = new O(i10, 23);
        f15270B = new O(i10, 24);
        f15271C = new O(i10, 25);
        f15272D = new O(i10, 26);
        f15273E = new O(i10, 27);
        f15274F = new O(i10, 28);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ O(int i10, int i11) {
        super(i10);
        this.f15295c = i11;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        Choreographer choreographer;
        Continuation continuation = null;
        switch (this.f15295c) {
            case 0:
                AndroidCompositionLocals_androidKt.b("LocalConfiguration");
                throw null;
            case 1:
                AndroidCompositionLocals_androidKt.b("LocalContext");
                throw null;
            case 2:
                AndroidCompositionLocals_androidKt.b("LocalImageVectorCache");
                throw null;
            case 3:
                AndroidCompositionLocals_androidKt.b("LocalResourceIdCache");
                throw null;
            case 4:
                AndroidCompositionLocals_androidKt.b("LocalView");
                throw null;
            case 5:
                if (Looper.myLooper() == Looper.getMainLooper()) {
                    choreographer = Choreographer.getInstance();
                } else {
                    C4061e c4061e = dl.W.f42970a;
                    choreographer = (Choreographer) dl.J.y(il.o.f47249a, new Rg.f(2, continuation, 1));
                }
                X x10 = new X(choreographer, P4.y.J(Looper.getMainLooper()));
                return x10.plus(x10.f15336k);
            case 6:
            case 7:
                return null;
            case 8:
                AbstractC0931u0.b("LocalAutofillManager");
                throw null;
            case 9:
                AbstractC0931u0.b("LocalAutofillTree");
                throw null;
            case 10:
                AbstractC0931u0.b("LocalClipboard");
                throw null;
            case 11:
                AbstractC0931u0.b("LocalClipboardManager");
                throw null;
            case 12:
                return Boolean.TRUE;
            case 13:
                AbstractC0931u0.b("LocalDensity");
                throw null;
            case 14:
                AbstractC0931u0.b("LocalFocusManager");
                throw null;
            case 15:
                AbstractC0931u0.b("LocalFontFamilyResolver");
                throw null;
            case 16:
                AbstractC0931u0.b("LocalFontLoader");
                throw null;
            case 17:
                AbstractC0931u0.b("LocalGraphicsContext");
                throw null;
            case 18:
                AbstractC0931u0.b("LocalHapticFeedback");
                throw null;
            case 19:
                AbstractC0931u0.b("LocalInputManager");
                throw null;
            case 20:
                AbstractC0931u0.b("LocalLayoutDirection");
                throw null;
            case 21:
                return null;
            case 22:
                return Boolean.FALSE;
            case 23:
            case BuildConfig.MIN_SDK_VERSION /* 24 */:
                return null;
            case AvailableCode.ERROR_ON_ACTIVITY_RESULT /* 25 */:
                AbstractC0931u0.b("LocalTextToolbar");
                throw null;
            case AvailableCode.ERROR_NO_ACTIVITY /* 26 */:
                AbstractC0931u0.b("LocalUriHandler");
                throw null;
            case AvailableCode.USER_IGNORE_PREVIOUS_POPUP /* 27 */:
                AbstractC0931u0.b("LocalViewConfiguration");
                throw null;
            default:
                AbstractC0931u0.b("LocalWindowInfo");
                throw null;
        }
    }
}
