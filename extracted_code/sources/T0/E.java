package T0;

import A0.C0067k;
import A0.ViewOnAttachStateChangeListenerC0062f;
import R1.C0747b;
import a1.AbstractC1100C;
import a1.AbstractC1110j;
import a1.C1101a;
import a1.C1109i;
import a1.C1111k;
import a1.C1117q;
import a1.C1118r;
import android.content.res.Resources;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Region;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.Parcelable;
import android.os.SystemClock;
import android.os.Trace;
import android.util.Log;
import android.view.View;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityManager;
import android.view.accessibility.AccessibilityNodeInfo;
import androidx.compose.ui.node.LayoutNode;
import androidx.compose.ui.node.NodeCoordinator;
import androidx.compose.ui.platform.AndroidComposeView;
import androidx.recyclerview.widget.LinearLayoutManager;
import com.google.firebase.messaging.C2637g;
import com.huawei.hms.maps.model.BitmapDescriptorFactory;
import com.talabat.R;
import d1.C2836g;
import java.util.ArrayList;
import java.util.List;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import org.chromium.net.impl.JavaUploadDataSinkBase;
import s1.AbstractC4768a;
import y.AbstractC5267j;
import y.AbstractC5270m;
import y.AbstractC5271n;
import y.AbstractC5272o;
import y.AbstractC5273p;
import y.C5243A;
import y.C5252J;
import y.C5264g;
import z0.C5364b;
import z0.C5365c;
import z0.C5366d;

/* loaded from: classes3.dex */
public final class E extends C0747b {

    /* renamed from: Q, reason: collision with root package name */
    public static final y.y f15209Q;

    /* renamed from: A, reason: collision with root package name */
    public boolean f15210A;

    /* renamed from: B, reason: collision with root package name */
    public B f15211B;

    /* renamed from: C, reason: collision with root package name */
    public y.z f15212C;

    /* renamed from: D, reason: collision with root package name */
    public final C5243A f15213D;

    /* renamed from: E, reason: collision with root package name */
    public final y.x f15214E;

    /* renamed from: F, reason: collision with root package name */
    public final y.x f15215F;

    /* renamed from: G, reason: collision with root package name */
    public final String f15216G;

    /* renamed from: H, reason: collision with root package name */
    public final String f15217H;

    /* renamed from: I, reason: collision with root package name */
    public final C2637g f15218I;

    /* renamed from: J, reason: collision with root package name */
    public final y.z f15219J;

    /* renamed from: K, reason: collision with root package name */
    public R0 f15220K;

    /* renamed from: L, reason: collision with root package name */
    public boolean f15221L;

    /* renamed from: M, reason: collision with root package name */
    public final y.x f15222M;

    /* renamed from: N, reason: collision with root package name */
    public final A2.b f15223N;

    /* renamed from: O, reason: collision with root package name */
    public final ArrayList f15224O;

    /* renamed from: P, reason: collision with root package name */
    public final D f15225P;

    /* renamed from: d, reason: collision with root package name */
    public final AndroidComposeView f15226d;

    /* renamed from: e, reason: collision with root package name */
    public int f15227e = LinearLayoutManager.INVALID_OFFSET;

    /* renamed from: f, reason: collision with root package name */
    public final D f15228f;

    /* renamed from: g, reason: collision with root package name */
    public final AccessibilityManager f15229g;

    /* renamed from: h, reason: collision with root package name */
    public long f15230h;

    /* renamed from: i, reason: collision with root package name */
    public final AccessibilityManagerAccessibilityStateChangeListenerC0938y f15231i;

    /* renamed from: j, reason: collision with root package name */
    public final AccessibilityManagerTouchExplorationStateChangeListenerC0940z f15232j;

    /* renamed from: k, reason: collision with root package name */
    public List f15233k;

    /* renamed from: l, reason: collision with root package name */
    public final Handler f15234l;
    public final A m;
    public int n;

    /* renamed from: o, reason: collision with root package name */
    public int f15235o;

    /* renamed from: p, reason: collision with root package name */
    public S1.f f15236p;

    /* renamed from: q, reason: collision with root package name */
    public S1.f f15237q;

    /* renamed from: r, reason: collision with root package name */
    public boolean f15238r;

    /* renamed from: s, reason: collision with root package name */
    public final y.z f15239s;

    /* renamed from: t, reason: collision with root package name */
    public final y.z f15240t;
    public final y.V u;

    /* renamed from: v, reason: collision with root package name */
    public final y.V f15241v;

    /* renamed from: w, reason: collision with root package name */
    public int f15242w;

    /* renamed from: x, reason: collision with root package name */
    public Integer f15243x;

    /* renamed from: y, reason: collision with root package name */
    public final C5264g f15244y;

    /* renamed from: z, reason: collision with root package name */
    public final fl.i f15245z;

    static {
        int[] iArr = {R.id.accessibility_custom_action_0, R.id.accessibility_custom_action_1, R.id.accessibility_custom_action_2, R.id.accessibility_custom_action_3, R.id.accessibility_custom_action_4, R.id.accessibility_custom_action_5, R.id.accessibility_custom_action_6, R.id.accessibility_custom_action_7, R.id.accessibility_custom_action_8, R.id.accessibility_custom_action_9, R.id.accessibility_custom_action_10, R.id.accessibility_custom_action_11, R.id.accessibility_custom_action_12, R.id.accessibility_custom_action_13, R.id.accessibility_custom_action_14, R.id.accessibility_custom_action_15, R.id.accessibility_custom_action_16, R.id.accessibility_custom_action_17, R.id.accessibility_custom_action_18, R.id.accessibility_custom_action_19, R.id.accessibility_custom_action_20, R.id.accessibility_custom_action_21, R.id.accessibility_custom_action_22, R.id.accessibility_custom_action_23, R.id.accessibility_custom_action_24, R.id.accessibility_custom_action_25, R.id.accessibility_custom_action_26, R.id.accessibility_custom_action_27, R.id.accessibility_custom_action_28, R.id.accessibility_custom_action_29, R.id.accessibility_custom_action_30, R.id.accessibility_custom_action_31};
        y.y yVar = AbstractC5270m.f57933a;
        y.y yVar2 = new y.y(32);
        int i10 = yVar2.f57932b;
        if (i10 < 0) {
            pj.c.h("");
            throw null;
        }
        int i11 = i10 + 32;
        yVar2.d(i11);
        int[] iArr2 = yVar2.f57931a;
        int i12 = yVar2.f57932b;
        if (i10 != i12) {
            ArraysKt.v(i11, i10, iArr2, iArr2, i12);
        }
        ArraysKt.z(i10, 0, iArr, iArr2, 12);
        yVar2.f57932b += 32;
        f15209Q = yVar2;
    }

    /* JADX WARN: Type inference failed for: r3v3, types: [T0.y] */
    /* JADX WARN: Type inference failed for: r3v4, types: [T0.z] */
    public E(AndroidComposeView androidComposeView) {
        this.f15226d = androidComposeView;
        int i10 = 0;
        this.f15228f = new D(this, i10);
        Object systemService = androidComposeView.getContext().getSystemService("accessibility");
        Intrinsics.b(systemService, "null cannot be cast to non-null type android.view.accessibility.AccessibilityManager");
        AccessibilityManager accessibilityManager = (AccessibilityManager) systemService;
        this.f15229g = accessibilityManager;
        this.f15230h = 100L;
        this.f15231i = new AccessibilityManager.AccessibilityStateChangeListener() { // from class: T0.y
            @Override // android.view.accessibility.AccessibilityManager.AccessibilityStateChangeListener
            public final void onAccessibilityStateChanged(boolean z5) {
                E e10 = E.this;
                e10.f15233k = z5 ? e10.f15229g.getEnabledAccessibilityServiceList(-1) : CollectionsKt.emptyList();
            }
        };
        this.f15232j = new AccessibilityManager.TouchExplorationStateChangeListener() { // from class: T0.z
            @Override // android.view.accessibility.AccessibilityManager.TouchExplorationStateChangeListener
            public final void onTouchExplorationStateChanged(boolean z5) {
                E e10 = E.this;
                e10.f15233k = e10.f15229g.getEnabledAccessibilityServiceList(-1);
            }
        };
        this.f15233k = accessibilityManager.getEnabledAccessibilityServiceList(-1);
        this.f15234l = new Handler(Looper.getMainLooper());
        this.m = new A(this, i10);
        this.n = LinearLayoutManager.INVALID_OFFSET;
        this.f15235o = LinearLayoutManager.INVALID_OFFSET;
        this.f15239s = new y.z();
        this.f15240t = new y.z();
        this.u = new y.V(0);
        this.f15241v = new y.V(0);
        this.f15242w = -1;
        this.f15244y = new C5264g(0);
        int i11 = 1;
        this.f15245z = Rd.A0.a(1, null, null, 6);
        this.f15210A = true;
        y.z zVar = AbstractC5272o.f57939a;
        Intrinsics.b(zVar, "null cannot be cast to non-null type androidx.collection.IntObjectMap<V of androidx.collection.IntObjectMapKt.intObjectMapOf>");
        this.f15212C = zVar;
        this.f15213D = new C5243A();
        this.f15214E = new y.x();
        this.f15215F = new y.x();
        this.f15216G = "android.view.accessibility.extra.EXTRA_DATA_TEST_TRAVERSALBEFORE_VAL";
        this.f15217H = "android.view.accessibility.extra.EXTRA_DATA_TEST_TRAVERSALAFTER_VAL";
        this.f15218I = new C2637g(12);
        this.f15219J = new y.z();
        C1117q a2 = androidComposeView.getSemanticsOwner().a();
        Intrinsics.b(zVar, "null cannot be cast to non-null type androidx.collection.IntObjectMap<V of androidx.collection.IntObjectMapKt.intObjectMapOf>");
        this.f15220K = new R0(a2, zVar);
        int i12 = AbstractC5267j.f57929a;
        this.f15222M = new y.x();
        androidComposeView.addOnAttachStateChangeListener(new ViewOnAttachStateChangeListenerC0062f(i11, this));
        this.f15223N = new A2.b(18, this);
        this.f15224O = new ArrayList();
        this.f15225P = new D(this, i11);
    }

    public static final boolean A(C1109i c1109i) {
        Function0 function0 = c1109i.f19628a;
        if (((Number) function0.invoke()).floatValue() > BitmapDescriptorFactory.HUE_RED) {
            return true;
        }
        ((Number) function0.invoke()).floatValue();
        ((Number) c1109i.f19629b.invoke()).floatValue();
        return false;
    }

    public static final boolean B(C1109i c1109i) {
        Function0 function0 = c1109i.f19628a;
        if (((Number) function0.invoke()).floatValue() < ((Number) c1109i.f19629b.invoke()).floatValue()) {
            return true;
        }
        ((Number) function0.invoke()).floatValue();
        return false;
    }

    public static /* synthetic */ void G(E e10, int i10, int i11, Integer num, int i12) {
        if ((i12 & 4) != 0) {
            num = null;
        }
        e10.F(i10, i11, num, null);
    }

    public static Rect N(A0.M m) {
        if (!(m instanceof A0.H) && !(m instanceof A0.I)) {
            return null;
        }
        C5365c n = m.n();
        return new Rect((int) n.f58660a, (int) n.f58661b, (int) n.f58662c, (int) n.f58663d);
    }

    public static float[] O(A0.M m) {
        if (!(m instanceof A0.I)) {
            return null;
        }
        C5366d c5366d = ((A0.I) m).f235e;
        long j10 = c5366d.f58671h;
        long j11 = c5366d.f58670g;
        long j12 = c5366d.f58669f;
        long j13 = c5366d.f58668e;
        return new float[]{Float.intBitsToFloat((int) (j13 >> 32)), Float.intBitsToFloat((int) (j13 & 4294967295L)), Float.intBitsToFloat((int) (j12 >> 32)), Float.intBitsToFloat((int) (j12 & 4294967295L)), Float.intBitsToFloat((int) (j11 >> 32)), Float.intBitsToFloat((int) (j11 & 4294967295L)), Float.intBitsToFloat((int) (j10 >> 32)), Float.intBitsToFloat((int) (j10 & 4294967295L))};
    }

    public static Region P(A0.M m) {
        if (!(m instanceof A0.G)) {
            return null;
        }
        A0.G g8 = (A0.G) m;
        C5365c n = g8.n();
        Region region = new Region(new Rect((int) n.f58660a, (int) n.f58661b, (int) n.f58662c, (int) n.f58663d));
        Region region2 = new Region();
        C0067k c0067k = g8.f233e;
        if (!(c0067k instanceof C0067k)) {
            throw new UnsupportedOperationException("Unable to obtain android.graphics.Path");
        }
        region2.setPath(c0067k.f309a, region);
        return region2;
    }

    public static CharSequence Q(CharSequence charSequence) {
        if (charSequence.length() != 0) {
            int i10 = 100000;
            if (charSequence.length() > 100000) {
                if (Character.isHighSurrogate(charSequence.charAt(99999)) && Character.isLowSurrogate(charSequence.charAt(100000))) {
                    i10 = 99999;
                }
                CharSequence subSequence = charSequence.subSequence(0, i10);
                Intrinsics.b(subSequence, "null cannot be cast to non-null type T of androidx.compose.ui.platform.AndroidComposeViewAccessibilityDelegateCompat.trimToSize");
                return subSequence;
            }
        }
        return charSequence;
    }

    public static String v(C1117q c1117q) {
        C2836g c2836g;
        if (c1117q != null) {
            C1111k c1111k = c1117q.f19669d;
            C5252J c5252j = c1111k.f19655a;
            a1.z zVar = a1.v.f19712a;
            if (c5252j.c(zVar)) {
                return AbstractC4768a.a((List) c1111k.n(zVar), ",", null, 62);
            }
            a1.z zVar2 = a1.v.f19701E;
            if (c5252j.c(zVar2)) {
                C2836g c2836g2 = (C2836g) a1.t.d(c1111k, zVar2);
                if (c2836g2 != null) {
                    return c2836g2.f41673b;
                }
            } else {
                List list = (List) a1.t.d(c1111k, a1.v.f19697A);
                if (list != null && (c2836g = (C2836g) CollectionsKt.L(list)) != null) {
                    return c2836g.f41673b;
                }
            }
        }
        return null;
    }

    public static final boolean z(C1109i c1109i, float f6) {
        Function0 function0 = c1109i.f19628a;
        if (f6 >= BitmapDescriptorFactory.HUE_RED || ((Number) function0.invoke()).floatValue() <= BitmapDescriptorFactory.HUE_RED) {
            return f6 > BitmapDescriptorFactory.HUE_RED && ((Number) function0.invoke()).floatValue() < ((Number) c1109i.f19629b.invoke()).floatValue();
        }
        return true;
    }

    public final int C(int i10) {
        if (i10 == this.f15226d.getSemanticsOwner().a().f19672g) {
            return -1;
        }
        return i10;
    }

    public final void D(C1117q c1117q, R0 r02) {
        int[] iArr = AbstractC5273p.f57940a;
        C5243A c5243a = new C5243A();
        List j10 = C1117q.j(4, c1117q);
        LayoutNode layoutNode = c1117q.f19668c;
        int size = j10.size();
        for (int i10 = 0; i10 < size; i10++) {
            C1117q c1117q2 = (C1117q) j10.get(i10);
            AbstractC5271n u = u();
            int i11 = c1117q2.f19672g;
            if (u.a(i11)) {
                if (!r02.f15312b.b(i11)) {
                    y(layoutNode);
                    return;
                }
                c5243a.a(i11);
            }
        }
        C5243A c5243a2 = r02.f15312b;
        int[] iArr2 = c5243a2.f57832b;
        long[] jArr = c5243a2.f57831a;
        int length = jArr.length - 2;
        if (length >= 0) {
            int i12 = 0;
            while (true) {
                long j11 = jArr[i12];
                if ((((~j11) << 7) & j11 & (-9187201950435737472L)) != -9187201950435737472L) {
                    int i13 = 8 - ((~(i12 - length)) >>> 31);
                    for (int i14 = 0; i14 < i13; i14++) {
                        if ((255 & j11) < 128 && !c5243a.b(iArr2[(i12 << 3) + i14])) {
                            y(layoutNode);
                            return;
                        }
                        j11 >>= 8;
                    }
                    if (i13 != 8) {
                        break;
                    }
                }
                if (i12 == length) {
                    break;
                } else {
                    i12++;
                }
            }
        }
        List j12 = C1117q.j(4, c1117q);
        int size2 = j12.size();
        for (int i15 = 0; i15 < size2; i15++) {
            C1117q c1117q3 = (C1117q) j12.get(i15);
            R0 r03 = (R0) this.f15219J.b(c1117q3.f19672g);
            if (r03 != null && u().a(c1117q3.f19672g)) {
                D(c1117q3, r03);
            }
        }
    }

    public final boolean E(AccessibilityEvent accessibilityEvent) {
        if (!w()) {
            return false;
        }
        if (accessibilityEvent.getEventType() == 2048 || accessibilityEvent.getEventType() == 32768) {
            this.f15238r = true;
        }
        try {
            return ((Boolean) this.f15228f.invoke(accessibilityEvent)).booleanValue();
        } finally {
            this.f15238r = false;
        }
    }

    public final boolean F(int i10, int i11, Integer num, List list) {
        if (i10 == Integer.MIN_VALUE || !w()) {
            return false;
        }
        AccessibilityEvent p10 = p(i10, i11);
        if (num != null) {
            p10.setContentChangeTypes(num.intValue());
        }
        if (list != null) {
            p10.setContentDescription(AbstractC4768a.a(list, ",", null, 62));
        }
        return E(p10);
    }

    public final void H(int i10, int i11, String str) {
        AccessibilityEvent p10 = p(C(i10), 32);
        p10.setContentChangeTypes(i11);
        if (str != null) {
            p10.getText().add(str);
        }
        E(p10);
    }

    public final void I(int i10) {
        B b7 = this.f15211B;
        if (b7 != null) {
            C1117q c1117q = b7.f15175a;
            if (i10 != c1117q.f19672g) {
                return;
            }
            if (SystemClock.uptimeMillis() - b7.f15180f <= 1000) {
                AccessibilityEvent p10 = p(C(c1117q.f19672g), 131072);
                p10.setFromIndex(b7.f15178d);
                p10.setToIndex(b7.f15179e);
                p10.setAction(b7.f15176b);
                p10.setMovementGranularity(b7.f15177c);
                p10.getText().add(v(c1117q));
                E(p10);
            }
        }
        this.f15211B = null;
    }

    /* JADX WARN: Code restructure failed: missing block: B:196:0x050b, code lost:
    
        if (r11 != null) goto L208;
     */
    /* JADX WARN: Code restructure failed: missing block: B:198:0x0510, code lost:
    
        if (r11 == null) goto L208;
     */
    /* JADX WARN: Removed duplicated region for block: B:201:0x051b  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x0119  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x0145  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void J(y.AbstractC5271n r59) {
        /*
            Method dump skipped, instructions count: 1681
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: T0.E.J(y.n):void");
    }

    public final void K(LayoutNode layoutNode, C5243A c5243a) {
        C1111k x10;
        LayoutNode c2;
        if (layoutNode.J() && !this.f15226d.getAndroidViewsHandler$ui_release().getLayoutNodeToHolder().containsKey(layoutNode)) {
            if (!layoutNode.f20938E.n(8)) {
                layoutNode = F.c(layoutNode, C0919o.f15425h);
            }
            if (layoutNode == null || (x10 = layoutNode.x()) == null) {
                return;
            }
            if (!x10.f19657c && (c2 = F.c(layoutNode, C0919o.f15424g)) != null) {
                layoutNode = c2;
            }
            int i10 = layoutNode.f20951b;
            if (c5243a.a(i10)) {
                G(this, C(i10), 2048, 1, 8);
            }
        }
    }

    public final void L(LayoutNode layoutNode) {
        if (layoutNode.J() && !this.f15226d.getAndroidViewsHandler$ui_release().getLayoutNodeToHolder().containsKey(layoutNode)) {
            int i10 = layoutNode.f20951b;
            C1109i c1109i = (C1109i) this.f15239s.b(i10);
            C1109i c1109i2 = (C1109i) this.f15240t.b(i10);
            if (c1109i == null && c1109i2 == null) {
                return;
            }
            AccessibilityEvent p10 = p(i10, 4096);
            if (c1109i != null) {
                p10.setScrollX((int) ((Number) c1109i.f19628a.invoke()).floatValue());
                p10.setMaxScrollX((int) ((Number) c1109i.f19629b.invoke()).floatValue());
            }
            if (c1109i2 != null) {
                p10.setScrollY((int) ((Number) c1109i2.f19628a.invoke()).floatValue());
                p10.setMaxScrollY((int) ((Number) c1109i2.f19629b.invoke()).floatValue());
            }
            E(p10);
        }
    }

    public final boolean M(C1117q c1117q, int i10, int i11, boolean z5) {
        String v10;
        C1111k c1111k = c1117q.f19669d;
        int i12 = c1117q.f19672g;
        a1.z zVar = AbstractC1110j.f19640i;
        if (c1111k.f19655a.c(zVar) && F.a(c1117q)) {
            Kj.n nVar = (Kj.n) ((C1101a) c1117q.f19669d.n(zVar)).f19615b;
            if (nVar != null) {
                return ((Boolean) nVar.invoke(Integer.valueOf(i10), Integer.valueOf(i11), Boolean.valueOf(z5))).booleanValue();
            }
        } else if ((i10 != i11 || i11 != this.f15242w) && (v10 = v(c1117q)) != null) {
            if (i10 < 0 || i10 != i11 || i11 > v10.length()) {
                i10 = -1;
            }
            this.f15242w = i10;
            boolean z6 = v10.length() > 0;
            E(r(C(i12), z6 ? Integer.valueOf(this.f15242w) : null, z6 ? Integer.valueOf(this.f15242w) : null, z6 ? Integer.valueOf(v10.length()) : null, v10));
            I(i12);
            return true;
        }
        return false;
    }

    /* JADX WARN: Code restructure failed: missing block: B:56:0x0139, code lost:
    
        r28 = r1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:57:0x0143, code lost:
    
        if (((r7 & ((~r7) << 6)) & r20) == 0) goto L53;
     */
    /* JADX WARN: Code restructure failed: missing block: B:60:0x0145, code lost:
    
        r25 = -1;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void R() {
        /*
            Method dump skipped, instructions count: 524
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: T0.E.R():void");
    }

    @Override // R1.C0747b
    public final P2.u b(View view) {
        return this.m;
    }

    public final void k(int i10, S1.f fVar, String str, Bundle bundle) {
        C1117q c1117q;
        A0.Q q5;
        Region P5;
        float[] O6;
        Rect N4;
        AccessibilityNodeInfo accessibilityNodeInfo;
        int i11;
        AccessibilityNodeInfo accessibilityNodeInfo2 = fVar.f14924a;
        C1118r c1118r = (C1118r) u().b(i10);
        if (c1118r == null || (c1117q = c1118r.f19673a) == null) {
            return;
        }
        C1111k c1111k = c1117q.f19669d;
        C5252J c5252j = c1111k.f19655a;
        String v10 = v(c1117q);
        if (Intrinsics.areEqual(str, this.f15216G)) {
            int d7 = this.f15214E.d(i10);
            if (d7 != -1) {
                accessibilityNodeInfo2.getExtras().putInt(str, d7);
                return;
            }
            return;
        }
        if (Intrinsics.areEqual(str, this.f15217H)) {
            int d8 = this.f15215F.d(i10);
            if (d8 != -1) {
                accessibilityNodeInfo2.getExtras().putInt(str, d8);
                return;
            }
            return;
        }
        if (!c5252j.c(AbstractC1110j.f19632a) || bundle == null || !Intrinsics.areEqual(str, "android.view.accessibility.extra.DATA_TEXT_CHARACTER_LOCATION_KEY")) {
            a1.z zVar = a1.v.f19733y;
            if (c5252j.c(zVar) && bundle != null && Intrinsics.areEqual(str, "androidx.compose.ui.semantics.testTag")) {
                String str2 = (String) a1.t.d(c1111k, zVar);
                if (str2 != null) {
                    accessibilityNodeInfo2.getExtras().putCharSequence(str, str2);
                    return;
                }
                return;
            }
            if (Intrinsics.areEqual(str, "androidx.compose.ui.semantics.id")) {
                accessibilityNodeInfo2.getExtras().putInt(str, c1117q.f19672g);
                return;
            }
            if (Intrinsics.areEqual(str, "androidx.compose.ui.semantics.shapeType")) {
                A0.Q q10 = (A0.Q) a1.t.d(c1111k, a1.v.f19711O);
                if (q10 != null) {
                    A0.M q11 = q(q10, c1117q);
                    if (q11 instanceof A0.H) {
                        accessibilityNodeInfo2.getExtras().putInt("androidx.compose.ui.semantics.shapeType", 0);
                        accessibilityNodeInfo2.getExtras().putParcelable("androidx.compose.ui.semantics.shapeRect", N(q11));
                        return;
                    } else if (q11 instanceof A0.I) {
                        accessibilityNodeInfo2.getExtras().putInt("androidx.compose.ui.semantics.shapeType", 1);
                        accessibilityNodeInfo2.getExtras().putParcelable("androidx.compose.ui.semantics.shapeRect", N(q11));
                        accessibilityNodeInfo2.getExtras().putFloatArray("androidx.compose.ui.semantics.shapeCorners", O(q11));
                        return;
                    } else {
                        if (!(q11 instanceof A0.G)) {
                            throw new NoWhenBranchMatchedException();
                        }
                        accessibilityNodeInfo2.getExtras().putInt("androidx.compose.ui.semantics.shapeType", 2);
                        accessibilityNodeInfo2.getExtras().putParcelable("androidx.compose.ui.semantics.shapeRegion", P(q11));
                        return;
                    }
                }
                return;
            }
            if (Intrinsics.areEqual(str, "androidx.compose.ui.semantics.shapeRect")) {
                A0.Q q12 = (A0.Q) a1.t.d(c1111k, a1.v.f19711O);
                if (q12 == null || (N4 = N(q(q12, c1117q))) == null) {
                    return;
                }
                accessibilityNodeInfo2.getExtras().putParcelable("androidx.compose.ui.semantics.shapeRect", N4);
                return;
            }
            if (Intrinsics.areEqual(str, "androidx.compose.ui.semantics.shapeCorners")) {
                A0.Q q13 = (A0.Q) a1.t.d(c1111k, a1.v.f19711O);
                if (q13 == null || (O6 = O(q(q13, c1117q))) == null) {
                    return;
                }
                accessibilityNodeInfo2.getExtras().putFloatArray("androidx.compose.ui.semantics.shapeCorners", O6);
                return;
            }
            if (!Intrinsics.areEqual(str, "androidx.compose.ui.semantics.shapeRegion") || (q5 = (A0.Q) a1.t.d(c1111k, a1.v.f19711O)) == null || (P5 = P(q(q5, c1117q))) == null) {
                return;
            }
            accessibilityNodeInfo2.getExtras().putParcelable("androidx.compose.ui.semantics.shapeRegion", P5);
            return;
        }
        int i12 = bundle.getInt("android.view.accessibility.extra.DATA_TEXT_CHARACTER_LOCATION_ARG_START_INDEX", -1);
        int i13 = bundle.getInt("android.view.accessibility.extra.DATA_TEXT_CHARACTER_LOCATION_ARG_LENGTH", -1);
        if (i13 > 0 && i12 >= 0) {
            if (i12 < (v10 != null ? v10.length() : Integer.MAX_VALUE)) {
                d1.J i14 = AbstractC0939y0.i(c1111k);
                if (i14 == null) {
                    return;
                }
                ArrayList arrayList = new ArrayList();
                int i15 = 0;
                while (i15 < i13) {
                    int i16 = i12 + i15;
                    RectF rectF = null;
                    if (i16 >= i14.f41635a.f41625a.f41673b.length()) {
                        arrayList.add(null);
                        accessibilityNodeInfo = accessibilityNodeInfo2;
                        i11 = i13;
                    } else {
                        C5365c b7 = i14.b(i16);
                        NodeCoordinator d10 = c1117q.d();
                        long j10 = 0;
                        if (d10 != null) {
                            if (!d10.P0().n) {
                                d10 = null;
                            }
                            if (d10 != null) {
                                j10 = d10.O(0L);
                            }
                        }
                        C5365c h6 = b7.h(j10);
                        C5365c g8 = c1117q.g();
                        if ((h6.f(g8) ? h6.d(g8) : null) != null) {
                            AndroidComposeView androidComposeView = this.f15226d;
                            long q14 = androidComposeView.q((Float.floatToRawIntBits(r10.f58661b) & 4294967295L) | (Float.floatToRawIntBits(r10.f58660a) << 32));
                            accessibilityNodeInfo = accessibilityNodeInfo2;
                            i11 = i13;
                            long q15 = androidComposeView.q((Float.floatToRawIntBits(r10.f58663d) & 4294967295L) | (Float.floatToRawIntBits(r10.f58662c) << 32));
                            int i17 = (int) (q14 >> 32);
                            int i18 = (int) (q15 >> 32);
                            int i19 = (int) (q14 & 4294967295L);
                            int i20 = (int) (q15 & 4294967295L);
                            rectF = new RectF(Math.min(Float.intBitsToFloat(i17), Float.intBitsToFloat(i18)), Math.min(Float.intBitsToFloat(i19), Float.intBitsToFloat(i20)), Math.max(Float.intBitsToFloat(i17), Float.intBitsToFloat(i18)), Math.max(Float.intBitsToFloat(i19), Float.intBitsToFloat(i20)));
                        } else {
                            accessibilityNodeInfo = accessibilityNodeInfo2;
                            i11 = i13;
                        }
                        arrayList.add(rectF);
                    }
                    i15++;
                    accessibilityNodeInfo2 = accessibilityNodeInfo;
                    i13 = i11;
                }
                accessibilityNodeInfo2.getExtras().putParcelableArray(str, (Parcelable[]) arrayList.toArray(new RectF[0]));
                return;
            }
        }
        Log.e("AccessibilityDelegate", "Invalid arguments for accessibility character locations");
    }

    public final Rect l(C1118r c1118r) {
        q1.p pVar = c1118r.f19674b;
        float f6 = pVar.f54254a;
        float f10 = pVar.f54255b;
        long floatToRawIntBits = (Float.floatToRawIntBits(f10) & 4294967295L) | (Float.floatToRawIntBits(f6) << 32);
        AndroidComposeView androidComposeView = this.f15226d;
        long q5 = androidComposeView.q(floatToRawIntBits);
        float f11 = pVar.f54256c;
        float f12 = pVar.f54257d;
        long q10 = androidComposeView.q((Float.floatToRawIntBits(f11) << 32) | (Float.floatToRawIntBits(f12) & 4294967295L));
        int i10 = (int) (q5 >> 32);
        int i11 = (int) (q10 >> 32);
        int i12 = (int) (q5 & 4294967295L);
        int i13 = (int) (q10 & 4294967295L);
        return new Rect((int) Math.floor(Math.min(Float.intBitsToFloat(i10), Float.intBitsToFloat(i11))), (int) Math.floor(Math.min(Float.intBitsToFloat(i12), Float.intBitsToFloat(i13))), (int) Math.ceil(Math.max(Float.intBitsToFloat(i10), Float.intBitsToFloat(i11))), (int) Math.ceil(Math.max(Float.intBitsToFloat(i12), Float.intBitsToFloat(i13))));
    }

    /* JADX WARN: Code restructure failed: missing block: B:39:0x00f4, code lost:
    
        if (dl.J.l(r5, r2) == r3) goto L49;
     */
    /* JADX WARN: Removed duplicated region for block: B:17:0x006b  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x006d  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0079 A[Catch: all -> 0x0039, TryCatch #1 {all -> 0x0039, blocks: (B:12:0x0032, B:15:0x005f, B:21:0x0071, B:23:0x0079, B:25:0x0082, B:27:0x0088, B:29:0x0097, B:31:0x009f, B:53:0x0049, B:55:0x0050), top: B:7:0x0028 }] */
    /* JADX WARN: Removed duplicated region for block: B:47:0x00fd  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x004d  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x002a  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:38:0x00f4 -> B:14:0x00f7). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object m(Cj.c r17) {
        /*
            Method dump skipped, instructions count: 264
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: T0.E.m(Cj.c):java.lang.Object");
    }

    public final boolean n(int i10, long j10, boolean z5) {
        a1.z zVar;
        int i11;
        C1109i c1109i;
        if (!Intrinsics.areEqual(Looper.getMainLooper().getThread(), Thread.currentThread())) {
            return false;
        }
        AbstractC5271n u = u();
        if (C5364b.b(j10, 9205357640488583168L) || (((9223372034707292159L & j10) + 36028792732385279L) & (-9223372034707292160L)) != 0) {
            return false;
        }
        if (z5) {
            zVar = a1.v.u;
        } else {
            if (z5) {
                throw new NoWhenBranchMatchedException();
            }
            zVar = a1.v.f19729t;
        }
        Object[] objArr = u.f57936c;
        long[] jArr = u.f57934a;
        int length = jArr.length - 2;
        if (length < 0) {
            return false;
        }
        int i12 = 0;
        boolean z6 = false;
        while (true) {
            long j11 = jArr[i12];
            if ((((~j11) << 7) & j11 & (-9187201950435737472L)) != -9187201950435737472L) {
                int i13 = 8;
                int i14 = 8 - ((~(i12 - length)) >>> 31);
                int i15 = 0;
                while (i15 < i14) {
                    if ((255 & j11) < 128) {
                        C1118r c1118r = (C1118r) objArr[(i12 << 3) + i15];
                        q1.p pVar = c1118r.f19674b;
                        float f6 = pVar.f54254a;
                        i11 = i13;
                        float f10 = pVar.f54255b;
                        float f11 = pVar.f54256c;
                        float f12 = pVar.f54257d;
                        float intBitsToFloat = Float.intBitsToFloat((int) (j10 >> 32));
                        float intBitsToFloat2 = Float.intBitsToFloat((int) (j10 & 4294967295L));
                        if (((intBitsToFloat2 < f12) & (intBitsToFloat >= f6) & (intBitsToFloat < f11) & (intBitsToFloat2 >= f10)) && (c1109i = (C1109i) a1.t.d(c1118r.f19673a.f19669d, zVar)) != null) {
                            Function0 function0 = c1109i.f19628a;
                            if (i10 < 0) {
                                if (((Number) function0.invoke()).floatValue() <= BitmapDescriptorFactory.HUE_RED) {
                                }
                                z6 = true;
                            } else {
                                if (((Number) function0.invoke()).floatValue() >= ((Number) c1109i.f19629b.invoke()).floatValue()) {
                                }
                                z6 = true;
                            }
                        }
                    } else {
                        i11 = i13;
                    }
                    j11 >>= i11;
                    i15++;
                    i13 = i11;
                }
                if (i14 != i13) {
                    return z6;
                }
            }
            if (i12 == length) {
                return z6;
            }
            i12++;
        }
    }

    public final void o() {
        Trace.beginSection("sendAccessibilitySemanticsStructureChangeEvents");
        try {
            if (w()) {
                D(this.f15226d.getSemanticsOwner().a(), this.f15220K);
            }
            Unit unit = Unit.INSTANCE;
            Trace.endSection();
            Trace.beginSection("sendSemanticsPropertyChangeEvents");
            try {
                J(u());
                Trace.endSection();
                Trace.beginSection("updateSemanticsNodesCopyAndPanes");
                try {
                    R();
                } finally {
                }
            } finally {
            }
        } catch (Throwable th2) {
            throw th2;
        }
    }

    public final AccessibilityEvent p(int i10, int i11) {
        C1118r c1118r;
        AccessibilityEvent obtain = AccessibilityEvent.obtain(i11);
        obtain.setEnabled(true);
        obtain.setClassName("android.view.View");
        AndroidComposeView androidComposeView = this.f15226d;
        obtain.setPackageName(androidComposeView.getContext().getPackageName());
        obtain.setSource(androidComposeView, i10);
        if (w() && (c1118r = (C1118r) u().b(i10)) != null) {
            C1117q c1117q = c1118r.f19673a;
            obtain.setPassword(c1117q.f19669d.f19655a.c(a1.v.f19706J));
            boolean areEqual = Intrinsics.areEqual(a1.t.d(c1117q.f19669d, a1.v.n), Boolean.TRUE);
            if (Build.VERSION.SDK_INT >= 34) {
                Qf.b.r(obtain, areEqual);
            }
        }
        return obtain;
    }

    public final A0.M q(A0.Q q5, C1117q c1117q) {
        NodeCoordinator d7 = c1117q.d();
        return q5.a(q1.s.k(d7 != null ? d7.f12599c : 0L), c1117q.f19668c.f20971y, this.f15226d.getDensity());
    }

    public final AccessibilityEvent r(int i10, Integer num, Integer num2, Integer num3, CharSequence charSequence) {
        AccessibilityEvent p10 = p(i10, JavaUploadDataSinkBase.DEFAULT_UPLOAD_BUFFER_SIZE);
        if (num != null) {
            p10.setFromIndex(num.intValue());
        }
        if (num2 != null) {
            p10.setToIndex(num2.intValue());
        }
        if (num3 != null) {
            p10.setItemCount(num3.intValue());
        }
        if (charSequence != null) {
            p10.getText().add(charSequence);
        }
        return p10;
    }

    public final int s(C1117q c1117q) {
        C1111k c1111k = c1117q.f19669d;
        C1111k c1111k2 = c1117q.f19669d;
        a1.z zVar = a1.v.f19712a;
        if (!c1111k.f19655a.c(a1.v.f19712a)) {
            a1.z zVar2 = a1.v.f19702F;
            if (c1111k2.f19655a.c(zVar2)) {
                return (int) (((d1.L) c1111k2.n(zVar2)).f41647a & 4294967295L);
            }
        }
        return this.f15242w;
    }

    public final int t(C1117q c1117q) {
        C1111k c1111k = c1117q.f19669d;
        C1111k c1111k2 = c1117q.f19669d;
        a1.z zVar = a1.v.f19712a;
        if (!c1111k.f19655a.c(a1.v.f19712a)) {
            a1.z zVar2 = a1.v.f19702F;
            if (c1111k2.f19655a.c(zVar2)) {
                return (int) (((d1.L) c1111k2.n(zVar2)).f41647a >> 32);
            }
        }
        return this.f15242w;
    }

    public final AbstractC5271n u() {
        if (this.f15210A) {
            this.f15210A = false;
            AndroidComposeView androidComposeView = this.f15226d;
            this.f15212C = a1.t.b(androidComposeView.getSemanticsOwner());
            if (w()) {
                y.z zVar = this.f15212C;
                Resources resources = androidComposeView.getContext().getResources();
                y.x xVar = this.f15214E;
                xVar.a();
                y.x xVar2 = this.f15215F;
                xVar2.a();
                C1118r c1118r = (C1118r) zVar.b(-1);
                C1117q c1117q = c1118r != null ? c1118r.f19673a : null;
                Intrinsics.checkNotNull(c1117q);
                ArrayList b7 = AbstractC1100C.b(c1117q, new A.P(15, zVar), new A.P(16, resources), kotlin.collections.o.h(c1117q));
                int O6 = CollectionsKt.O(b7);
                int i10 = 1;
                if (1 <= O6) {
                    while (true) {
                        int i11 = ((C1117q) b7.get(i10 - 1)).f19672g;
                        int i12 = ((C1117q) b7.get(i10)).f19672g;
                        xVar.f(i11, i12);
                        xVar2.f(i12, i11);
                        if (i10 == O6) {
                            break;
                        }
                        i10++;
                    }
                }
            }
        }
        return this.f15212C;
    }

    public final boolean w() {
        return this.f15229g.isEnabled() && !this.f15233k.isEmpty();
    }

    public final boolean x() {
        if (Intrinsics.areEqual(null, Boolean.TRUE)) {
            return true;
        }
        if (Intrinsics.areEqual(null, Boolean.FALSE)) {
            return false;
        }
        if (Build.VERSION.SDK_INT >= 34) {
            return Qf.b.m(this.f15229g);
        }
        return true;
    }

    public final void y(LayoutNode layoutNode) {
        if (this.f15244y.add(layoutNode)) {
            this.f15245z.n(Unit.INSTANCE);
        }
    }
}
