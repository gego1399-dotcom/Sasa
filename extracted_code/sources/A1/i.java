package A1;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.util.Log;
import android.util.SparseIntArray;
import com.google.android.material.button.MaterialButton;
import com.huawei.hms.adapter.internal.AvailableCode;
import com.oppwa.mobile.connect.BuildConfig;
import org.mp4parser.boxes.microsoft.XtraBox;

/* loaded from: classes3.dex */
public final class i {

    /* renamed from: j0, reason: collision with root package name */
    public static final SparseIntArray f425j0;

    /* renamed from: A, reason: collision with root package name */
    public int f426A;

    /* renamed from: B, reason: collision with root package name */
    public int f427B;

    /* renamed from: C, reason: collision with root package name */
    public int f428C;

    /* renamed from: D, reason: collision with root package name */
    public int f429D;

    /* renamed from: E, reason: collision with root package name */
    public int f430E;

    /* renamed from: F, reason: collision with root package name */
    public int f431F;

    /* renamed from: G, reason: collision with root package name */
    public int f432G;

    /* renamed from: H, reason: collision with root package name */
    public int f433H;

    /* renamed from: I, reason: collision with root package name */
    public int f434I;

    /* renamed from: J, reason: collision with root package name */
    public int f435J;

    /* renamed from: K, reason: collision with root package name */
    public int f436K;

    /* renamed from: L, reason: collision with root package name */
    public int f437L;

    /* renamed from: M, reason: collision with root package name */
    public int f438M;

    /* renamed from: N, reason: collision with root package name */
    public int f439N;

    /* renamed from: O, reason: collision with root package name */
    public float f440O;

    /* renamed from: P, reason: collision with root package name */
    public float f441P;

    /* renamed from: Q, reason: collision with root package name */
    public int f442Q;

    /* renamed from: R, reason: collision with root package name */
    public int f443R;

    /* renamed from: S, reason: collision with root package name */
    public int f444S;

    /* renamed from: T, reason: collision with root package name */
    public int f445T;

    /* renamed from: U, reason: collision with root package name */
    public int f446U;

    /* renamed from: V, reason: collision with root package name */
    public int f447V;

    /* renamed from: W, reason: collision with root package name */
    public int f448W;

    /* renamed from: X, reason: collision with root package name */
    public int f449X;

    /* renamed from: Y, reason: collision with root package name */
    public float f450Y;

    /* renamed from: Z, reason: collision with root package name */
    public float f451Z;

    /* renamed from: a, reason: collision with root package name */
    public boolean f452a;

    /* renamed from: a0, reason: collision with root package name */
    public int f453a0;

    /* renamed from: b, reason: collision with root package name */
    public int f454b;
    public int b0;

    /* renamed from: c, reason: collision with root package name */
    public int f455c;
    public int c0;

    /* renamed from: d, reason: collision with root package name */
    public int f456d;

    /* renamed from: d0, reason: collision with root package name */
    public int[] f457d0;

    /* renamed from: e, reason: collision with root package name */
    public int f458e;

    /* renamed from: e0, reason: collision with root package name */
    public String f459e0;

    /* renamed from: f, reason: collision with root package name */
    public float f460f;

    /* renamed from: f0, reason: collision with root package name */
    public String f461f0;

    /* renamed from: g, reason: collision with root package name */
    public int f462g;

    /* renamed from: g0, reason: collision with root package name */
    public boolean f463g0;

    /* renamed from: h, reason: collision with root package name */
    public int f464h;

    /* renamed from: h0, reason: collision with root package name */
    public boolean f465h0;

    /* renamed from: i, reason: collision with root package name */
    public int f466i;

    /* renamed from: i0, reason: collision with root package name */
    public boolean f467i0;

    /* renamed from: j, reason: collision with root package name */
    public int f468j;

    /* renamed from: k, reason: collision with root package name */
    public int f469k;

    /* renamed from: l, reason: collision with root package name */
    public int f470l;
    public int m;
    public int n;

    /* renamed from: o, reason: collision with root package name */
    public int f471o;

    /* renamed from: p, reason: collision with root package name */
    public int f472p;

    /* renamed from: q, reason: collision with root package name */
    public int f473q;

    /* renamed from: r, reason: collision with root package name */
    public int f474r;

    /* renamed from: s, reason: collision with root package name */
    public int f475s;

    /* renamed from: t, reason: collision with root package name */
    public float f476t;
    public float u;

    /* renamed from: v, reason: collision with root package name */
    public String f477v;

    /* renamed from: w, reason: collision with root package name */
    public int f478w;

    /* renamed from: x, reason: collision with root package name */
    public int f479x;

    /* renamed from: y, reason: collision with root package name */
    public float f480y;

    /* renamed from: z, reason: collision with root package name */
    public int f481z;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        f425j0 = sparseIntArray;
        sparseIntArray.append(38, 24);
        sparseIntArray.append(39, 25);
        sparseIntArray.append(41, 28);
        sparseIntArray.append(42, 29);
        sparseIntArray.append(47, 35);
        sparseIntArray.append(46, 34);
        sparseIntArray.append(20, 4);
        sparseIntArray.append(19, 3);
        sparseIntArray.append(17, 1);
        sparseIntArray.append(55, 6);
        sparseIntArray.append(56, 7);
        sparseIntArray.append(27, 17);
        sparseIntArray.append(28, 18);
        sparseIntArray.append(29, 19);
        sparseIntArray.append(0, 26);
        sparseIntArray.append(43, 31);
        sparseIntArray.append(44, 32);
        sparseIntArray.append(26, 10);
        sparseIntArray.append(25, 9);
        sparseIntArray.append(59, 13);
        sparseIntArray.append(62, 16);
        sparseIntArray.append(60, 14);
        sparseIntArray.append(57, 11);
        sparseIntArray.append(61, 15);
        sparseIntArray.append(58, 12);
        sparseIntArray.append(50, 38);
        sparseIntArray.append(36, 37);
        sparseIntArray.append(35, 39);
        sparseIntArray.append(49, 40);
        sparseIntArray.append(34, 20);
        sparseIntArray.append(48, 36);
        sparseIntArray.append(24, 5);
        sparseIntArray.append(37, 76);
        sparseIntArray.append(45, 76);
        sparseIntArray.append(40, 76);
        sparseIntArray.append(18, 76);
        sparseIntArray.append(16, 76);
        sparseIntArray.append(3, 23);
        sparseIntArray.append(5, 27);
        sparseIntArray.append(7, 30);
        sparseIntArray.append(8, 8);
        sparseIntArray.append(4, 33);
        sparseIntArray.append(6, 2);
        sparseIntArray.append(1, 22);
        sparseIntArray.append(2, 21);
        sparseIntArray.append(21, 61);
        sparseIntArray.append(23, 62);
        sparseIntArray.append(22, 63);
        sparseIntArray.append(54, 69);
        sparseIntArray.append(33, 70);
        sparseIntArray.append(12, 71);
        sparseIntArray.append(10, 72);
        sparseIntArray.append(11, 73);
        sparseIntArray.append(13, 74);
        sparseIntArray.append(9, 75);
    }

    public final void a(Context context, AttributeSet attributeSet) {
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, q.f511d);
        int indexCount = obtainStyledAttributes.getIndexCount();
        for (int i10 = 0; i10 < indexCount; i10++) {
            int index = obtainStyledAttributes.getIndex(i10);
            SparseIntArray sparseIntArray = f425j0;
            int i11 = sparseIntArray.get(index);
            if (i11 == 80) {
                this.f463g0 = obtainStyledAttributes.getBoolean(index, this.f463g0);
            } else if (i11 != 81) {
                switch (i11) {
                    case 1:
                        this.f471o = m.f(obtainStyledAttributes, index, this.f471o);
                        break;
                    case 2:
                        this.f431F = obtainStyledAttributes.getDimensionPixelSize(index, this.f431F);
                        break;
                    case 3:
                        this.n = m.f(obtainStyledAttributes, index, this.n);
                        break;
                    case 4:
                        this.m = m.f(obtainStyledAttributes, index, this.m);
                        break;
                    case 5:
                        this.f477v = obtainStyledAttributes.getString(index);
                        break;
                    case 6:
                        this.f481z = obtainStyledAttributes.getDimensionPixelOffset(index, this.f481z);
                        break;
                    case 7:
                        this.f426A = obtainStyledAttributes.getDimensionPixelOffset(index, this.f426A);
                        break;
                    case 8:
                        this.f432G = obtainStyledAttributes.getDimensionPixelSize(index, this.f432G);
                        break;
                    case 9:
                        this.f475s = m.f(obtainStyledAttributes, index, this.f475s);
                        break;
                    case 10:
                        this.f474r = m.f(obtainStyledAttributes, index, this.f474r);
                        break;
                    case 11:
                        this.f437L = obtainStyledAttributes.getDimensionPixelSize(index, this.f437L);
                        break;
                    case 12:
                        this.f438M = obtainStyledAttributes.getDimensionPixelSize(index, this.f438M);
                        break;
                    case 13:
                        this.f434I = obtainStyledAttributes.getDimensionPixelSize(index, this.f434I);
                        break;
                    case 14:
                        this.f436K = obtainStyledAttributes.getDimensionPixelSize(index, this.f436K);
                        break;
                    case 15:
                        this.f439N = obtainStyledAttributes.getDimensionPixelSize(index, this.f439N);
                        break;
                    case 16:
                        this.f435J = obtainStyledAttributes.getDimensionPixelSize(index, this.f435J);
                        break;
                    case 17:
                        this.f456d = obtainStyledAttributes.getDimensionPixelOffset(index, this.f456d);
                        break;
                    case 18:
                        this.f458e = obtainStyledAttributes.getDimensionPixelOffset(index, this.f458e);
                        break;
                    case 19:
                        this.f460f = obtainStyledAttributes.getFloat(index, this.f460f);
                        break;
                    case 20:
                        this.f476t = obtainStyledAttributes.getFloat(index, this.f476t);
                        break;
                    case 21:
                        this.f455c = obtainStyledAttributes.getLayoutDimension(index, this.f455c);
                        break;
                    case 22:
                        this.f454b = obtainStyledAttributes.getLayoutDimension(index, this.f454b);
                        break;
                    case 23:
                        this.f428C = obtainStyledAttributes.getDimensionPixelSize(index, this.f428C);
                        break;
                    case BuildConfig.MIN_SDK_VERSION /* 24 */:
                        this.f462g = m.f(obtainStyledAttributes, index, this.f462g);
                        break;
                    case AvailableCode.ERROR_ON_ACTIVITY_RESULT /* 25 */:
                        this.f464h = m.f(obtainStyledAttributes, index, this.f464h);
                        break;
                    case AvailableCode.ERROR_NO_ACTIVITY /* 26 */:
                        this.f427B = obtainStyledAttributes.getInt(index, this.f427B);
                        break;
                    case AvailableCode.USER_IGNORE_PREVIOUS_POPUP /* 27 */:
                        this.f429D = obtainStyledAttributes.getDimensionPixelSize(index, this.f429D);
                        break;
                    case AvailableCode.APP_IS_BACKGROUND_OR_LOCKED /* 28 */:
                        this.f466i = m.f(obtainStyledAttributes, index, this.f466i);
                        break;
                    case AvailableCode.HMS_IS_SPOOF /* 29 */:
                        this.f468j = m.f(obtainStyledAttributes, index, this.f468j);
                        break;
                    case AvailableCode.USER_ALREADY_KNOWS_SERVICE_UNAVAILABLE /* 30 */:
                        this.f433H = obtainStyledAttributes.getDimensionPixelSize(index, this.f433H);
                        break;
                    case AvailableCode.CURRENT_SHOWING_SERVICE_UNAVAILABLE /* 31 */:
                        this.f472p = m.f(obtainStyledAttributes, index, this.f472p);
                        break;
                    case MaterialButton.ICON_GRAVITY_TEXT_TOP /* 32 */:
                        this.f473q = m.f(obtainStyledAttributes, index, this.f473q);
                        break;
                    case BuildConfig.TARGET_SDK_VERSION /* 33 */:
                        this.f430E = obtainStyledAttributes.getDimensionPixelSize(index, this.f430E);
                        break;
                    case 34:
                        this.f470l = m.f(obtainStyledAttributes, index, this.f470l);
                        break;
                    case 35:
                        this.f469k = m.f(obtainStyledAttributes, index, this.f469k);
                        break;
                    case 36:
                        this.u = obtainStyledAttributes.getFloat(index, this.u);
                        break;
                    case 37:
                        this.f441P = obtainStyledAttributes.getFloat(index, this.f441P);
                        break;
                    case 38:
                        this.f440O = obtainStyledAttributes.getFloat(index, this.f440O);
                        break;
                    case 39:
                        this.f442Q = obtainStyledAttributes.getInt(index, this.f442Q);
                        break;
                    case 40:
                        this.f443R = obtainStyledAttributes.getInt(index, this.f443R);
                        break;
                    default:
                        switch (i11) {
                            case 54:
                                this.f444S = obtainStyledAttributes.getInt(index, this.f444S);
                                break;
                            case 55:
                                this.f445T = obtainStyledAttributes.getInt(index, this.f445T);
                                break;
                            case 56:
                                this.f446U = obtainStyledAttributes.getDimensionPixelSize(index, this.f446U);
                                break;
                            case 57:
                                this.f447V = obtainStyledAttributes.getDimensionPixelSize(index, this.f447V);
                                break;
                            case 58:
                                this.f448W = obtainStyledAttributes.getDimensionPixelSize(index, this.f448W);
                                break;
                            case 59:
                                this.f449X = obtainStyledAttributes.getDimensionPixelSize(index, this.f449X);
                                break;
                            default:
                                switch (i11) {
                                    case 61:
                                        this.f478w = m.f(obtainStyledAttributes, index, this.f478w);
                                        break;
                                    case 62:
                                        this.f479x = obtainStyledAttributes.getDimensionPixelSize(index, this.f479x);
                                        break;
                                    case 63:
                                        this.f480y = obtainStyledAttributes.getFloat(index, this.f480y);
                                        break;
                                    default:
                                        switch (i11) {
                                            case 69:
                                                this.f450Y = obtainStyledAttributes.getFloat(index, 1.0f);
                                                break;
                                            case 70:
                                                this.f451Z = obtainStyledAttributes.getFloat(index, 1.0f);
                                                break;
                                            case 71:
                                                Log.e("ConstraintSet", "CURRENTLY UNSUPPORTED");
                                                break;
                                            case XtraBox.MP4_XTRA_BT_GUID /* 72 */:
                                                this.f453a0 = obtainStyledAttributes.getInt(index, this.f453a0);
                                                break;
                                            case 73:
                                                this.b0 = obtainStyledAttributes.getDimensionPixelSize(index, this.b0);
                                                break;
                                            case 74:
                                                this.f459e0 = obtainStyledAttributes.getString(index);
                                                break;
                                            case 75:
                                                this.f467i0 = obtainStyledAttributes.getBoolean(index, this.f467i0);
                                                break;
                                            case 76:
                                                Log.w("ConstraintSet", "unused attribute 0x" + Integer.toHexString(index) + "   " + sparseIntArray.get(index));
                                                break;
                                            case 77:
                                                this.f461f0 = obtainStyledAttributes.getString(index);
                                                break;
                                            default:
                                                Log.w("ConstraintSet", "Unknown attribute 0x" + Integer.toHexString(index) + "   " + sparseIntArray.get(index));
                                                break;
                                        }
                                }
                        }
                }
            } else {
                this.f465h0 = obtainStyledAttributes.getBoolean(index, this.f465h0);
            }
        }
        obtainStyledAttributes.recycle();
    }
}
