package androidx.fragment.app;

import android.view.View;
import android.view.ViewGroup;
import com.huawei.hms.maps.model.BitmapDescriptorFactory;
import com.talabat.R;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.Objects;
import java.util.WeakHashMap;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.CollectionsKt__MutableCollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import y.C5263f;

/* renamed from: androidx.fragment.app.p, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1317p {

    /* renamed from: a, reason: collision with root package name */
    public final ViewGroup f21586a;

    /* renamed from: b, reason: collision with root package name */
    public final ArrayList f21587b;

    /* renamed from: c, reason: collision with root package name */
    public final ArrayList f21588c;

    /* renamed from: d, reason: collision with root package name */
    public boolean f21589d;

    /* renamed from: e, reason: collision with root package name */
    public boolean f21590e;

    /* renamed from: f, reason: collision with root package name */
    public boolean f21591f;

    public C1317p(ViewGroup container) {
        Intrinsics.d(container, "container");
        this.f21586a = container;
        this.f21587b = new ArrayList();
        this.f21588c = new ArrayList();
    }

    public static void f(C5263f c5263f, View view) {
        WeakHashMap weakHashMap = R1.W.f13115a;
        String transitionName = view.getTransitionName();
        if (transitionName != null) {
            c5263f.put(transitionName, view);
        }
        if (view instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) view;
            int childCount = viewGroup.getChildCount();
            for (int i10 = 0; i10 < childCount; i10++) {
                View childAt = viewGroup.getChildAt(i10);
                if (childAt.getVisibility() == 0) {
                    f(c5263f, childAt);
                }
            }
        }
    }

    public static final C1317p j(ViewGroup container, k0 fragmentManager) {
        Intrinsics.d(container, "container");
        Intrinsics.d(fragmentManager, "fragmentManager");
        Intrinsics.c(fragmentManager.K(), "fragmentManager.specialEffectsControllerFactory");
        Object tag = container.getTag(R.id.special_effects_controller_view_tag);
        if (tag instanceof C1317p) {
            return (C1317p) tag;
        }
        C1317p c1317p = new C1317p(container);
        container.setTag(R.id.special_effects_controller_view_tag, c1317p);
        return c1317p;
    }

    public static boolean k(ArrayList arrayList) {
        boolean z5;
        Iterator it = arrayList.iterator();
        loop0: while (true) {
            z5 = true;
            while (it.hasNext()) {
                H0 h02 = (H0) it.next();
                if (!h02.f21445k.isEmpty()) {
                    ArrayList arrayList2 = h02.f21445k;
                    if (arrayList2 == null || !arrayList2.isEmpty()) {
                        Iterator it2 = arrayList2.iterator();
                        while (it2.hasNext()) {
                            if (!((G0) it2.next()).b()) {
                                break;
                            }
                        }
                    }
                }
                z5 = false;
            }
            break loop0;
        }
        if (z5) {
            ArrayList arrayList3 = new ArrayList();
            Iterator it3 = arrayList.iterator();
            while (it3.hasNext()) {
                CollectionsKt__MutableCollectionsKt.addAll(arrayList3, ((H0) it3.next()).f21445k);
            }
            if (!arrayList3.isEmpty()) {
                return true;
            }
        }
        return false;
    }

    public final void a(H0 operation) {
        Intrinsics.d(operation, "operation");
        if (operation.f21443i) {
            int i10 = operation.f21435a;
            View requireView = operation.f21437c.requireView();
            Intrinsics.c(requireView, "operation.fragment.requireView()");
            Re.j.b(i10, requireView, this.f21586a);
            operation.f21443i = false;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:100:0x042a, code lost:
    
        if (r6.f21445k.isEmpty() != false) goto L216;
     */
    /* JADX WARN: Code restructure failed: missing block: B:103:0x0439, code lost:
    
        if (r6.f21435a != 3) goto L156;
     */
    /* JADX WARN: Code restructure failed: missing block: B:104:0x043b, code lost:
    
        r6.f21443i = r15;
     */
    /* JADX WARN: Code restructure failed: missing block: B:105:0x043d, code lost:
    
        r6.f21444j.add(new androidx.fragment.app.C1304g(r4));
        r7 = true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:110:0x0430, code lost:
    
        if (androidx.fragment.app.k0.L(r21) == false) goto L222;
     */
    /* JADX WARN: Code restructure failed: missing block: B:112:0x0432, code lost:
    
        java.util.Objects.toString(r5);
     */
    /* JADX WARN: Code restructure failed: missing block: B:116:0x041e, code lost:
    
        r1.add(r4);
     */
    /* JADX WARN: Code restructure failed: missing block: B:120:0x044a, code lost:
    
        r1 = r1.iterator();
     */
    /* JADX WARN: Code restructure failed: missing block: B:122:0x0452, code lost:
    
        if (r1.hasNext() == false) goto L226;
     */
    /* JADX WARN: Code restructure failed: missing block: B:123:0x0454, code lost:
    
        r3 = (androidx.fragment.app.C1300e) r1.next();
        r4 = r3.a();
        r5 = r4.f21437c;
     */
    /* JADX WARN: Code restructure failed: missing block: B:124:0x0460, code lost:
    
        if (r2 != false) goto L225;
     */
    /* JADX WARN: Code restructure failed: missing block: B:126:0x046c, code lost:
    
        if (r7 == false) goto L230;
     */
    /* JADX WARN: Code restructure failed: missing block: B:128:0x0478, code lost:
    
        r4.f21444j.add(new androidx.fragment.app.C1298d(r3));
     */
    /* JADX WARN: Code restructure failed: missing block: B:133:0x0472, code lost:
    
        if (androidx.fragment.app.k0.L(r21) == false) goto L234;
     */
    /* JADX WARN: Code restructure failed: missing block: B:135:0x0474, code lost:
    
        java.util.Objects.toString(r5);
     */
    /* JADX WARN: Code restructure failed: missing block: B:140:0x0466, code lost:
    
        if (androidx.fragment.app.k0.L(r21) == false) goto L236;
     */
    /* JADX WARN: Code restructure failed: missing block: B:142:0x0468, code lost:
    
        java.util.Objects.toString(r5);
     */
    /* JADX WARN: Code restructure failed: missing block: B:146:0x0483, code lost:
    
        return;
     */
    /* JADX WARN: Code restructure failed: missing block: B:147:0x01b0, code lost:
    
        r6 = new java.util.ArrayList();
        r9 = new java.util.ArrayList();
        r9 = new y.C5263f(0);
        r11 = new java.util.ArrayList<>();
        r12 = new java.util.ArrayList<>();
        r12 = new y.C5263f(0);
        r17 = r12;
        r13 = new y.C5263f(0);
        r18 = r3.iterator();
     */
    /* JADX WARN: Code restructure failed: missing block: B:148:0x01de, code lost:
    
        r6 = null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:150:0x01e3, code lost:
    
        if (r18.hasNext() == false) goto L238;
     */
    /* JADX WARN: Code restructure failed: missing block: B:151:0x01e5, code lost:
    
        r20 = (androidx.fragment.app.C1316o) r18.next();
     */
    /* JADX WARN: Code restructure failed: missing block: B:152:0x01ef, code lost:
    
        if (r20.g() == false) goto L240;
     */
    /* JADX WARN: Code restructure failed: missing block: B:153:0x01f1, code lost:
    
        if (r2 == null) goto L241;
     */
    /* JADX WARN: Code restructure failed: missing block: B:154:0x01f3, code lost:
    
        r21 = r15;
        r15 = r2.f21437c;
     */
    /* JADX WARN: Code restructure failed: missing block: B:155:0x01f7, code lost:
    
        if (r4 == null) goto L242;
     */
    /* JADX WARN: Code restructure failed: missing block: B:157:0x0355, code lost:
    
        r22 = r1;
        r23 = r2;
        r27 = r3;
        r24 = r4;
     */
    /* JADX WARN: Code restructure failed: missing block: B:158:0x0368, code lost:
    
        r3 = r27;
        r15 = r21;
        r1 = r22;
        r2 = r23;
        r4 = r24;
     */
    /* JADX WARN: Code restructure failed: missing block: B:15:0x004f, code lost:
    
        r2 = (androidx.fragment.app.H0) r2;
        r1 = r27.listIterator(r27.size());
     */
    /* JADX WARN: Code restructure failed: missing block: B:162:0x01f9, code lost:
    
        r6 = r4.f21437c;
        r11 = r5.y(r5.h(r20.e()));
        r8 = r6.getSharedElementSourceNames();
        r22 = r1;
        kotlin.jvm.internal.Intrinsics.c(r8, "lastIn.fragment.sharedElementSourceNames");
        r1 = r15.getSharedElementSourceNames();
        r23 = r2;
        kotlin.jvm.internal.Intrinsics.c(r1, "firstOut.fragment.sharedElementSourceNames");
        r2 = r15.getSharedElementTargetNames();
        r27 = r3;
        kotlin.jvm.internal.Intrinsics.c(r2, "firstOut.fragment.sharedElementTargetNames");
        r3 = r2.size();
        r24 = r4;
        r4 = 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:163:0x0230, code lost:
    
        if (r4 >= r3) goto L247;
     */
    /* JADX WARN: Code restructure failed: missing block: B:164:0x0232, code lost:
    
        r17 = r3;
        r3 = r8.indexOf(r2.get(r4));
        r25 = r2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:165:0x023f, code lost:
    
        if (r3 == (-1)) goto L249;
     */
    /* JADX WARN: Code restructure failed: missing block: B:166:0x0241, code lost:
    
        r8.set(r3, r1.get(r4));
     */
    /* JADX WARN: Code restructure failed: missing block: B:168:0x0248, code lost:
    
        r4 = r4 + 1;
        r3 = r17;
        r2 = r25;
     */
    /* JADX WARN: Code restructure failed: missing block: B:171:0x024f, code lost:
    
        r1 = r6.getSharedElementTargetNames();
        kotlin.jvm.internal.Intrinsics.c(r1, "lastIn.fragment.sharedElementTargetNames");
     */
    /* JADX WARN: Code restructure failed: missing block: B:172:0x0258, code lost:
    
        if (r28 != false) goto L99;
     */
    /* JADX WARN: Code restructure failed: missing block: B:173:0x025a, code lost:
    
        r15.getExitTransitionCallback();
        r6.getEnterTransitionCallback();
        r2 = new kotlin.Pair(null, null);
     */
    /* JADX WARN: Code restructure failed: missing block: B:174:0x0273, code lost:
    
        A.B.u(r2.f50799a);
        A.B.u(r2.f50800b);
        r2 = r8.size();
        r4 = 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:175:0x0283, code lost:
    
        if (r4 >= r2) goto L250;
     */
    /* JADX WARN: Code restructure failed: missing block: B:176:0x0285, code lost:
    
        r3 = r8.get(r4);
        r17 = r2;
        kotlin.jvm.internal.Intrinsics.c(r3, "exitingNames[i]");
        r2 = r1.get(r4);
        kotlin.jvm.internal.Intrinsics.c(r2, "enteringNames[i]");
        r9.put(r3, r2);
        r4 = r4 + 1;
        r2 = r17;
     */
    /* JADX WARN: Code restructure failed: missing block: B:179:0x02ac, code lost:
    
        if (androidx.fragment.app.k0.L(r21) == false) goto L113;
     */
    /* JADX WARN: Code restructure failed: missing block: B:17:0x005f, code lost:
    
        if (r1.hasPrevious() == false) goto L186;
     */
    /* JADX WARN: Code restructure failed: missing block: B:180:0x02ae, code lost:
    
        r2 = r1.iterator();
     */
    /* JADX WARN: Code restructure failed: missing block: B:182:0x02b6, code lost:
    
        if (r2.hasNext() == false) goto L251;
     */
    /* JADX WARN: Code restructure failed: missing block: B:183:0x02b8, code lost:
    
        r3 = r2.next();
     */
    /* JADX WARN: Code restructure failed: missing block: B:185:0x02bf, code lost:
    
        r2 = r8.iterator();
     */
    /* JADX WARN: Code restructure failed: missing block: B:187:0x02c7, code lost:
    
        if (r2.hasNext() == false) goto L252;
     */
    /* JADX WARN: Code restructure failed: missing block: B:188:0x02c9, code lost:
    
        r3 = r2.next();
     */
    /* JADX WARN: Code restructure failed: missing block: B:18:0x0061, code lost:
    
        r10 = r1.previous();
        r11 = (androidx.fragment.app.H0) r10;
        r12 = r11.f21437c.mView;
        kotlin.jvm.internal.Intrinsics.c(r12, "operation.fragment.mView");
     */
    /* JADX WARN: Code restructure failed: missing block: B:190:0x02d0, code lost:
    
        r2 = r15.mView;
        kotlin.jvm.internal.Intrinsics.c(r2, "firstOut.fragment.mView");
        f(r12, r2);
        r12.m(r8);
        r9.m(r12.keySet());
        r2 = r6.mView;
        kotlin.jvm.internal.Intrinsics.c(r2, "lastIn.fragment.mView");
        f(r13, r2);
        r13.m(r1);
        r13.m(r9.values());
        androidx.fragment.app.v0.a(r9, r13);
        r6 = 27;
        kotlin.collections.CollectionsKt.o0((Ak.J) r12.entrySet(), new A.P(r6, r9.keySet()));
        kotlin.collections.CollectionsKt.o0((Ak.J) r13.entrySet(), new A.P(r6, r9.values()));
     */
    /* JADX WARN: Code restructure failed: missing block: B:191:0x0325, code lost:
    
        if (r9.isEmpty() == false) goto L116;
     */
    /* JADX WARN: Code restructure failed: missing block: B:192:0x0345, code lost:
    
        r3 = r27;
        r17 = r8;
        r6 = r11;
        r15 = r21;
        r2 = r23;
        r4 = r24;
        r11 = r1;
        r1 = r22;
     */
    /* JADX WARN: Code restructure failed: missing block: B:195:0x0327, code lost:
    
        java.util.Objects.toString(r11);
        r23.toString();
        r24.toString();
        r6.clear();
        r9.clear();
        r3 = r27;
        r11 = r1;
        r17 = r8;
        r15 = r21;
        r1 = r22;
        r2 = r23;
        r4 = r24;
     */
    /* JADX WARN: Code restructure failed: missing block: B:196:0x0267, code lost:
    
        r15.getEnterTransitionCallback();
        r6.getExitTransitionCallback();
        r2 = new kotlin.Pair(null, null);
     */
    /* JADX WARN: Code restructure failed: missing block: B:198:0x035e, code lost:
    
        r22 = r1;
        r23 = r2;
        r27 = r3;
        r24 = r4;
        r21 = r15;
     */
    /* JADX WARN: Code restructure failed: missing block: B:19:0x0075, code lost:
    
        if (r12.getAlpha() != com.huawei.hms.maps.model.BitmapDescriptorFactory.HUE_RED) goto L29;
     */
    /* JADX WARN: Code restructure failed: missing block: B:201:0x0374, code lost:
    
        r22 = r1;
        r23 = r2;
        r27 = r3;
        r24 = r4;
        r21 = r15;
     */
    /* JADX WARN: Code restructure failed: missing block: B:202:0x037e, code lost:
    
        if (r6 != null) goto L131;
     */
    /* JADX WARN: Code restructure failed: missing block: B:204:0x0384, code lost:
    
        if (r27.isEmpty() == false) goto L125;
     */
    /* JADX WARN: Code restructure failed: missing block: B:205:0x0386, code lost:
    
        r15 = false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:206:0x0389, code lost:
    
        r1 = r27.iterator();
     */
    /* JADX WARN: Code restructure failed: missing block: B:208:0x0391, code lost:
    
        if (r1.hasNext() == false) goto L253;
     */
    /* JADX WARN: Code restructure failed: missing block: B:210:0x039d, code lost:
    
        if (((androidx.fragment.app.C1316o) r1.next()).f() != null) goto L254;
     */
    /* JADX WARN: Code restructure failed: missing block: B:214:0x03a0, code lost:
    
        r15 = false;
        r1 = new androidx.fragment.app.C1315n(r27, r23, r24, r5, r6, r6, r9, r9, r11, r17, r12, r13, r28);
        r2 = r27.iterator();
     */
    /* JADX WARN: Code restructure failed: missing block: B:216:0x03b9, code lost:
    
        if (r2.hasNext() == false) goto L256;
     */
    /* JADX WARN: Code restructure failed: missing block: B:217:0x03bb, code lost:
    
        ((androidx.fragment.app.C1316o) r2.next()).a().f21444j.add(r1);
     */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x007b, code lost:
    
        if (r12.getVisibility() != 0) goto L29;
     */
    /* JADX WARN: Code restructure failed: missing block: B:221:0x007e, code lost:
    
        r12 = r12.getVisibility();
     */
    /* JADX WARN: Code restructure failed: missing block: B:222:0x0082, code lost:
    
        if (r12 == 0) goto L191;
     */
    /* JADX WARN: Code restructure failed: missing block: B:224:0x0084, code lost:
    
        if (r12 == 4) goto L36;
     */
    /* JADX WARN: Code restructure failed: missing block: B:225:0x0086, code lost:
    
        if (r12 != 8) goto L185;
     */
    /* JADX WARN: Code restructure failed: missing block: B:228:0x0092, code lost:
    
        throw new java.lang.IllegalArgumentException(j0.f.f(r12, "Unknown visibility "));
     */
    /* JADX WARN: Code restructure failed: missing block: B:231:0x0098, code lost:
    
        r10 = 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x0095, code lost:
    
        if (r11.f21435a != 2) goto L190;
     */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x0099, code lost:
    
        r4 = r10;
     */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x00a0, code lost:
    
        if (androidx.fragment.app.k0.L(2) == false) goto L43;
     */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x00a2, code lost:
    
        java.util.Objects.toString(r2);
        java.util.Objects.toString(r4);
     */
    /* JADX WARN: Code restructure failed: missing block: B:29:0x00a8, code lost:
    
        r1 = new java.util.ArrayList();
        r3 = new java.util.ArrayList();
        r5 = ((androidx.fragment.app.H0) kotlin.collections.CollectionsKt.V(r27)).f21437c;
        r6 = r27.iterator();
     */
    /* JADX WARN: Code restructure failed: missing block: B:31:0x00c2, code lost:
    
        if (r6.hasNext() == false) goto L192;
     */
    /* JADX WARN: Code restructure failed: missing block: B:32:0x00c4, code lost:
    
        r7 = ((androidx.fragment.app.H0) r6.next()).f21437c.mAnimationInfo;
        r10 = r5.mAnimationInfo;
        r7.f21385b = r10.f21385b;
        r7.f21386c = r10.f21386c;
        r7.f21387d = r10.f21387d;
        r7.f21388e = r10.f21388e;
     */
    /* JADX WARN: Code restructure failed: missing block: B:34:0x00e1, code lost:
    
        r5 = r27.iterator();
     */
    /* JADX WARN: Code restructure failed: missing block: B:35:0x00e5, code lost:
    
        r7 = false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:36:0x00ec, code lost:
    
        if (r5.hasNext() == false) goto L193;
     */
    /* JADX WARN: Code restructure failed: missing block: B:37:0x00ee, code lost:
    
        r6 = (androidx.fragment.app.H0) r5.next();
        r1.add(new androidx.fragment.app.C1300e(r6, r28));
     */
    /* JADX WARN: Code restructure failed: missing block: B:38:0x00fe, code lost:
    
        if (r28 == false) goto L54;
     */
    /* JADX WARN: Code restructure failed: missing block: B:39:0x0100, code lost:
    
        if (r6 != r2) goto L194;
     */
    /* JADX WARN: Code restructure failed: missing block: B:40:0x0102, code lost:
    
        r7 = true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:42:0x0108, code lost:
    
        r3.add(new androidx.fragment.app.C1316o(r6, r28, r7));
        r6.f21438d.add(new T2.p(15, r26, r6));
     */
    /* JADX WARN: Code restructure failed: missing block: B:44:0x0105, code lost:
    
        if (r6 != r4) goto L196;
     */
    /* JADX WARN: Code restructure failed: missing block: B:47:0x011b, code lost:
    
        r5 = new java.util.ArrayList();
        r3 = r3.iterator();
     */
    /* JADX WARN: Code restructure failed: missing block: B:49:0x0128, code lost:
    
        if (r3.hasNext() == false) goto L198;
     */
    /* JADX WARN: Code restructure failed: missing block: B:50:0x012a, code lost:
    
        r6 = r3.next();
     */
    /* JADX WARN: Code restructure failed: missing block: B:51:0x0135, code lost:
    
        if (((androidx.fragment.app.C1316o) r6).b() != false) goto L200;
     */
    /* JADX WARN: Code restructure failed: missing block: B:53:0x0137, code lost:
    
        r5.add(r6);
     */
    /* JADX WARN: Code restructure failed: missing block: B:58:0x013b, code lost:
    
        r3 = new java.util.ArrayList();
        r5 = r5.iterator();
     */
    /* JADX WARN: Code restructure failed: missing block: B:60:0x0148, code lost:
    
        if (r5.hasNext() == false) goto L203;
     */
    /* JADX WARN: Code restructure failed: missing block: B:61:0x014a, code lost:
    
        r6 = r5.next();
     */
    /* JADX WARN: Code restructure failed: missing block: B:62:0x0155, code lost:
    
        if (((androidx.fragment.app.C1316o) r6).c() == null) goto L205;
     */
    /* JADX WARN: Code restructure failed: missing block: B:64:0x0157, code lost:
    
        r3.add(r6);
     */
    /* JADX WARN: Code restructure failed: missing block: B:69:0x015b, code lost:
    
        r5 = r3.iterator();
        r5 = null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:71:0x0165, code lost:
    
        if (r5.hasNext() == false) goto L208;
     */
    /* JADX WARN: Code restructure failed: missing block: B:72:0x0167, code lost:
    
        r9 = (androidx.fragment.app.C1316o) r5.next();
        r10 = r9.c();
     */
    /* JADX WARN: Code restructure failed: missing block: B:73:0x0171, code lost:
    
        if (r5 == null) goto L209;
     */
    /* JADX WARN: Code restructure failed: missing block: B:74:0x0173, code lost:
    
        if (r10 != r5) goto L207;
     */
    /* JADX WARN: Code restructure failed: missing block: B:77:0x01a4, code lost:
    
        throw new java.lang.IllegalArgumentException(("Mixing framework transitions and AndroidX transitions is not allowed. Fragment " + r9.a().f21437c + " returned Transition " + r9.f() + " which uses a different Transition type than other Fragments.").toString());
     */
    /* JADX WARN: Code restructure failed: missing block: B:80:0x01a5, code lost:
    
        r5 = r10;
     */
    /* JADX WARN: Code restructure failed: missing block: B:83:0x01a7, code lost:
    
        if (r5 != null) goto L81;
     */
    /* JADX WARN: Code restructure failed: missing block: B:84:0x01a9, code lost:
    
        r22 = r1;
        r21 = 2;
        r15 = false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:85:0x03cb, code lost:
    
        r1 = new java.util.ArrayList();
        r2 = new java.util.ArrayList();
        r3 = r22.iterator();
     */
    /* JADX WARN: Code restructure failed: missing block: B:87:0x03dd, code lost:
    
        if (r3.hasNext() == false) goto L211;
     */
    /* JADX WARN: Code restructure failed: missing block: B:88:0x03df, code lost:
    
        kotlin.collections.CollectionsKt__MutableCollectionsKt.addAll(r2, ((androidx.fragment.app.C1300e) r3.next()).a().f21445k);
     */
    /* JADX WARN: Code restructure failed: missing block: B:90:0x03ef, code lost:
    
        r2 = r2.isEmpty();
        r3 = r22.iterator();
        r7 = r15;
     */
    /* JADX WARN: Code restructure failed: missing block: B:92:0x03fc, code lost:
    
        if (r3.hasNext() == false) goto L213;
     */
    /* JADX WARN: Code restructure failed: missing block: B:93:0x03fe, code lost:
    
        r4 = (androidx.fragment.app.C1300e) r3.next();
        r5 = r26.f21586a.getContext();
        r6 = r4.a();
        kotlin.jvm.internal.Intrinsics.c(r5, "context");
        r5 = r4.c(r5);
     */
    /* JADX WARN: Code restructure failed: missing block: B:94:0x0417, code lost:
    
        if (r5 != null) goto L212;
     */
    /* JADX WARN: Code restructure failed: missing block: B:97:0x041c, code lost:
    
        if (r5.f21455b != null) goto L214;
     */
    /* JADX WARN: Code restructure failed: missing block: B:99:0x0422, code lost:
    
        r5 = r6.f21437c;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r10v1 */
    /* JADX WARN: Type inference failed for: r10v2 */
    /* JADX WARN: Type inference failed for: r10v8, types: [java.lang.Object] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void b(java.util.ArrayList r27, boolean r28) {
        /*
            Method dump skipped, instructions count: 1156
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.fragment.app.C1317p.b(java.util.ArrayList, boolean):void");
    }

    public final void c(List operations) {
        Intrinsics.d(operations, "operations");
        List list = operations;
        ArrayList arrayList = new ArrayList();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            CollectionsKt__MutableCollectionsKt.addAll(arrayList, ((H0) it.next()).f21445k);
        }
        List G02 = CollectionsKt.G0(CollectionsKt.K0(arrayList));
        int size = G02.size();
        for (int i10 = 0; i10 < size; i10++) {
            ((G0) G02.get(i10)).d(this.f21586a);
        }
        int size2 = operations.size();
        for (int i11 = 0; i11 < size2; i11++) {
            a((H0) operations.get(i11));
        }
        List G03 = CollectionsKt.G0(list);
        int size3 = G03.size();
        for (int i12 = 0; i12 < size3; i12++) {
            H0 h02 = (H0) G03.get(i12);
            if (h02.f21445k.isEmpty()) {
                h02.b();
            }
        }
    }

    public final void d(int i10, int i11, r0 r0Var) {
        synchronized (this.f21587b) {
            try {
                I i12 = r0Var.f21598c;
                Intrinsics.c(i12, "fragmentStateManager.fragment");
                H0 g8 = g(i12);
                if (g8 == null) {
                    I i13 = r0Var.f21598c;
                    g8 = i13.mTransitioning ? h(i13) : null;
                }
                if (g8 != null) {
                    g8.d(i10, i11);
                    return;
                }
                final H0 h02 = new H0(i10, i11, r0Var);
                this.f21587b.add(h02);
                final int i14 = 0;
                h02.f21438d.add(new Runnable(this) { // from class: androidx.fragment.app.F0

                    /* renamed from: b, reason: collision with root package name */
                    public final /* synthetic */ C1317p f21403b;

                    {
                        this.f21403b = this;
                    }

                    @Override // java.lang.Runnable
                    public final void run() {
                        switch (i14) {
                            case 0:
                                C1317p c1317p = this.f21403b;
                                ArrayList arrayList = c1317p.f21587b;
                                H0 h03 = h02;
                                if (arrayList.contains(h03)) {
                                    int i15 = h03.f21435a;
                                    View view = h03.f21437c.mView;
                                    Intrinsics.c(view, "operation.fragment.mView");
                                    Re.j.b(i15, view, c1317p.f21586a);
                                    break;
                                }
                                break;
                            default:
                                C1317p c1317p2 = this.f21403b;
                                ArrayList arrayList2 = c1317p2.f21587b;
                                H0 h04 = h02;
                                arrayList2.remove(h04);
                                c1317p2.f21588c.remove(h04);
                                break;
                        }
                    }
                });
                final int i15 = 1;
                h02.f21438d.add(new Runnable(this) { // from class: androidx.fragment.app.F0

                    /* renamed from: b, reason: collision with root package name */
                    public final /* synthetic */ C1317p f21403b;

                    {
                        this.f21403b = this;
                    }

                    @Override // java.lang.Runnable
                    public final void run() {
                        switch (i15) {
                            case 0:
                                C1317p c1317p = this.f21403b;
                                ArrayList arrayList = c1317p.f21587b;
                                H0 h03 = h02;
                                if (arrayList.contains(h03)) {
                                    int i152 = h03.f21435a;
                                    View view = h03.f21437c.mView;
                                    Intrinsics.c(view, "operation.fragment.mView");
                                    Re.j.b(i152, view, c1317p.f21586a);
                                    break;
                                }
                                break;
                            default:
                                C1317p c1317p2 = this.f21403b;
                                ArrayList arrayList2 = c1317p2.f21587b;
                                H0 h04 = h02;
                                arrayList2.remove(h04);
                                c1317p2.f21588c.remove(h04);
                                break;
                        }
                    }
                });
                Unit unit = Unit.INSTANCE;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public final void e() {
        boolean z5;
        if (this.f21591f) {
            return;
        }
        if (!this.f21586a.isAttachedToWindow()) {
            i();
            this.f21590e = false;
            return;
        }
        synchronized (this.f21587b) {
            try {
                ArrayList I02 = CollectionsKt.I0(this.f21588c);
                this.f21588c.clear();
                Iterator it = I02.iterator();
                while (true) {
                    z5 = true;
                    if (!it.hasNext()) {
                        break;
                    }
                    H0 h02 = (H0) it.next();
                    if (this.f21587b.isEmpty() || !h02.f21437c.mTransitioning) {
                        z5 = false;
                    }
                    h02.f21441g = z5;
                }
                Iterator it2 = I02.iterator();
                while (it2.hasNext()) {
                    H0 h03 = (H0) it2.next();
                    if (this.f21589d) {
                        if (k0.L(2)) {
                            Objects.toString(h03);
                        }
                        h03.b();
                    } else {
                        if (k0.L(2)) {
                            Objects.toString(h03);
                        }
                        h03.a(this.f21586a);
                    }
                    this.f21589d = false;
                    if (!h03.f21440f) {
                        this.f21588c.add(h03);
                    }
                }
                if (!this.f21587b.isEmpty()) {
                    n();
                    ArrayList I03 = CollectionsKt.I0(this.f21587b);
                    if (I03.isEmpty()) {
                        return;
                    }
                    this.f21587b.clear();
                    this.f21588c.addAll(I03);
                    k0.L(2);
                    b(I03, this.f21590e);
                    boolean k10 = k(I03);
                    Iterator it3 = I03.iterator();
                    boolean z6 = true;
                    while (it3.hasNext()) {
                        if (!((H0) it3.next()).f21437c.mTransitioning) {
                            z6 = false;
                        }
                    }
                    if (!z6 || k10) {
                        z5 = false;
                    }
                    this.f21589d = z5;
                    k0.L(2);
                    if (!z6) {
                        m(I03);
                        c(I03);
                    } else if (k10) {
                        m(I03);
                        int size = I03.size();
                        for (int i10 = 0; i10 < size; i10++) {
                            a((H0) I03.get(i10));
                        }
                    }
                    this.f21590e = false;
                    k0.L(2);
                }
                Unit unit = Unit.INSTANCE;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public final H0 g(I i10) {
        Object obj;
        Iterator it = this.f21587b.iterator();
        while (true) {
            if (!it.hasNext()) {
                obj = null;
                break;
            }
            obj = it.next();
            H0 h02 = (H0) obj;
            if (Intrinsics.areEqual(h02.f21437c, i10) && !h02.f21439e) {
                break;
            }
        }
        return (H0) obj;
    }

    public final H0 h(I i10) {
        Object obj;
        Iterator it = this.f21588c.iterator();
        while (true) {
            if (!it.hasNext()) {
                obj = null;
                break;
            }
            obj = it.next();
            H0 h02 = (H0) obj;
            if (Intrinsics.areEqual(h02.f21437c, i10) && !h02.f21439e) {
                break;
            }
        }
        return (H0) obj;
    }

    public final void i() {
        k0.L(2);
        boolean isAttachedToWindow = this.f21586a.isAttachedToWindow();
        synchronized (this.f21587b) {
            try {
                n();
                m(this.f21587b);
                ArrayList I02 = CollectionsKt.I0(this.f21588c);
                Iterator it = I02.iterator();
                while (it.hasNext()) {
                    ((H0) it.next()).f21441g = false;
                }
                Iterator it2 = I02.iterator();
                while (it2.hasNext()) {
                    H0 h02 = (H0) it2.next();
                    if (k0.L(2)) {
                        if (!isAttachedToWindow) {
                            Objects.toString(this.f21586a);
                        }
                        Objects.toString(h02);
                    }
                    h02.a(this.f21586a);
                }
                ArrayList I03 = CollectionsKt.I0(this.f21587b);
                Iterator it3 = I03.iterator();
                while (it3.hasNext()) {
                    ((H0) it3.next()).f21441g = false;
                }
                Iterator it4 = I03.iterator();
                while (it4.hasNext()) {
                    H0 h03 = (H0) it4.next();
                    if (k0.L(2)) {
                        if (!isAttachedToWindow) {
                            Objects.toString(this.f21586a);
                        }
                        Objects.toString(h03);
                    }
                    h03.a(this.f21586a);
                }
                Unit unit = Unit.INSTANCE;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public final void l() {
        Object obj;
        synchronized (this.f21587b) {
            try {
                n();
                ArrayList arrayList = this.f21587b;
                ListIterator listIterator = arrayList.listIterator(arrayList.size());
                while (true) {
                    if (!listIterator.hasPrevious()) {
                        obj = null;
                        break;
                    }
                    obj = listIterator.previous();
                    H0 h02 = (H0) obj;
                    View view = h02.f21437c.mView;
                    Intrinsics.c(view, "operation.fragment.mView");
                    char c2 = 4;
                    if (view.getAlpha() != BitmapDescriptorFactory.HUE_RED || view.getVisibility() != 0) {
                        int visibility = view.getVisibility();
                        if (visibility == 0) {
                            c2 = 2;
                        } else if (visibility != 4) {
                            if (visibility != 8) {
                                throw new IllegalArgumentException("Unknown visibility " + visibility);
                            }
                            c2 = 3;
                        }
                    }
                    if (h02.f21435a == 2 && c2 != 2) {
                        break;
                    }
                }
                H0 h03 = (H0) obj;
                I i10 = h03 != null ? h03.f21437c : null;
                this.f21591f = i10 != null ? i10.isPostponed() : false;
                Unit unit = Unit.INSTANCE;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public final void m(List list) {
        int size = list.size();
        for (int i10 = 0; i10 < size; i10++) {
            H0 h02 = (H0) list.get(i10);
            r0 r0Var = h02.f21446l;
            if (!h02.f21442h) {
                h02.f21442h = true;
                int i11 = h02.f21436b;
                if (i11 == 2) {
                    I i12 = r0Var.f21598c;
                    Intrinsics.c(i12, "fragmentStateManager.fragment");
                    View findFocus = i12.mView.findFocus();
                    if (findFocus != null) {
                        i12.setFocusedView(findFocus);
                        if (k0.L(2)) {
                            findFocus.toString();
                            i12.toString();
                        }
                    }
                    View requireView = h02.f21437c.requireView();
                    Intrinsics.c(requireView, "this.fragment.requireView()");
                    if (requireView.getParent() == null) {
                        r0Var.a();
                        requireView.setAlpha(BitmapDescriptorFactory.HUE_RED);
                    }
                    if (requireView.getAlpha() == BitmapDescriptorFactory.HUE_RED && requireView.getVisibility() == 0) {
                        requireView.setVisibility(4);
                    }
                    requireView.setAlpha(i12.getPostOnViewCreatedAlpha());
                } else if (i11 == 3) {
                    I i13 = r0Var.f21598c;
                    Intrinsics.c(i13, "fragmentStateManager.fragment");
                    View requireView2 = i13.requireView();
                    Intrinsics.c(requireView2, "fragment.requireView()");
                    if (k0.L(2)) {
                        Objects.toString(requireView2.findFocus());
                        requireView2.toString();
                        i13.toString();
                    }
                    requireView2.clearFocus();
                }
            }
        }
        ArrayList arrayList = new ArrayList();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            CollectionsKt__MutableCollectionsKt.addAll(arrayList, ((H0) it.next()).f21445k);
        }
        List G02 = CollectionsKt.G0(CollectionsKt.K0(arrayList));
        int size2 = G02.size();
        for (int i14 = 0; i14 < size2; i14++) {
            ((G0) G02.get(i14)).g(this.f21586a);
        }
    }

    public final void n() {
        Iterator it = this.f21587b.iterator();
        while (it.hasNext()) {
            H0 h02 = (H0) it.next();
            int i10 = 2;
            if (h02.f21436b == 2) {
                View requireView = h02.f21437c.requireView();
                Intrinsics.c(requireView, "fragment.requireView()");
                int visibility = requireView.getVisibility();
                if (visibility != 0) {
                    i10 = 4;
                    if (visibility != 4) {
                        if (visibility != 8) {
                            throw new IllegalArgumentException(j0.f.f(visibility, "Unknown visibility "));
                        }
                        i10 = 3;
                    }
                }
                h02.d(i10, 1);
            }
        }
    }
}
