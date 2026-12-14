package com.google.android.gms.auth.api.signin.internal;

import A.B;
import A.s0;
import A0.InterfaceC0074s;
import C2.C0210c;
import E6.E;
import H1.l;
import L6.C0577c;
import L6.v;
import L6.x;
import P4.y;
import Q0.I;
import R3.F;
import S0.C0871h0;
import S0.F0;
import S0.u0;
import a1.AbstractC1115o;
import a1.C1111k;
import android.accounts.Account;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Typeface;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.Bundle;
import android.os.Parcel;
import android.os.ParcelFileDescriptor;
import android.util.AttributeSet;
import android.util.Log;
import android.util.TypedValue;
import android.view.View;
import androidx.appcompat.widget.C1255u;
import androidx.appcompat.widget.W;
import androidx.compose.ui.node.LayoutNode;
import androidx.compose.ui.platform.AndroidComposeView;
import ci.C1658z;
import ci.J0;
import ci.V0;
import com.bumptech.glide.load.ImageHeaderParser$ImageType;
import com.checkout.components.interfaces.component.ApmSubmitHandler;
import com.google.android.gms.common.Scopes;
import com.google.android.gms.common.api.internal.RemoteCall;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.internal.auth.AbstractC2078q;
import com.google.android.gms.internal.auth.T0;
import com.google.android.gms.internal.auth.U0;
import com.google.android.gms.internal.auth.W0;
import com.google.android.gms.internal.measurement.AbstractC2205j0;
import com.google.android.gms.internal.measurement.V;
import com.google.android.gms.maps.model.TileOverlayOptions;
import com.google.android.gms.tasks.Task;
import com.google.android.recaptcha.internal.AbstractC2434g6;
import com.google.android.recaptcha.internal.C2446i0;
import com.google.android.recaptcha.internal.C2534s;
import com.google.android.recaptcha.internal.C6;
import com.google.android.recaptcha.internal.E3;
import com.google.android.recaptcha.internal.H7;
import com.google.android.recaptcha.internal.K7;
import com.google.android.recaptcha.internal.U5;
import com.google.android.recaptcha.internal.d8;
import com.google.android.recaptcha.internal.f8;
import com.huawei.hms.maps.model.BitmapDescriptorFactory;
import dc.C2914i0;
import gd.s;
import h0.InterfaceC3476c;
import id.AbstractC3754b;
import id.AbstractC3755c;
import id.C3753a;
import id.C3756d;
import id.C3757e;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileInputStream;
import java.io.Serializable;
import java.math.BigDecimal;
import java.math.BigInteger;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.security.GeneralSecurityException;
import java.security.spec.ECPoint;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Currency;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.NoSuchElementException;
import java.util.Set;
import java.util.Timer;
import java.util.UUID;
import java.util.concurrent.ScheduledFuture;
import jd.C3935c;
import jd.C3937e;
import k3.p;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import o2.C4479d;
import q1.InterfaceC4633e;
import q1.t;
import rh.C4724c;
import rh.InterfaceC4723b;
import t0.AbstractC4836q;
import t1.q;
import tc.C4874j;
import tc.InterfaceC4870f;
import y.C5243A;
import y.C5252J;
import y.S;
import z2.C5387m;

/* loaded from: classes3.dex */
public final class i implements InterfaceC4723b, InterfaceC4870f, v, Q6.a, InterfaceC3476c, ApmSubmitHandler, Q1.d, RemoteCall {

    /* renamed from: e, reason: collision with root package name */
    public static i f28674e;

    /* renamed from: f, reason: collision with root package name */
    public static Timer f28675f;

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f28676a;

    /* renamed from: b, reason: collision with root package name */
    public Object f28677b;

    /* renamed from: c, reason: collision with root package name */
    public Object f28678c;

    /* renamed from: d, reason: collision with root package name */
    public Object f28679d;

    public /* synthetic */ i(int i10) {
        this.f28676a = i10;
    }

    public static i J(Context context, AttributeSet attributeSet, int[] iArr, int i10) {
        return new i(context, context.obtainStyledAttributes(attributeSet, iArr, i10, 0));
    }

    private final void P() {
    }

    private final void Q() {
    }

    public static synchronized i R(Context context) {
        i iVar;
        synchronized (i.class) {
            Context applicationContext = context.getApplicationContext();
            synchronized (i.class) {
                iVar = f28674e;
                if (iVar == null) {
                    iVar = new i(applicationContext, 0);
                    f28674e = iVar;
                }
            }
            return iVar;
        }
        return iVar;
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x00c3  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0034  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0023  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.Object V(com.google.android.gms.auth.api.signin.internal.i r11, java.util.List r12, Cj.c r13) {
        /*
            boolean r0 = r13 instanceof com.google.android.recaptcha.internal.C2513p4
            if (r0 == 0) goto L13
            r0 = r13
            com.google.android.recaptcha.internal.p4 r0 = (com.google.android.recaptcha.internal.C2513p4) r0
            int r1 = r0.m
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.m = r1
            goto L18
        L13:
            com.google.android.recaptcha.internal.p4 r0 = new com.google.android.recaptcha.internal.p4
            r0.<init>(r11, r13)
        L18:
            java.lang.Object r13 = r0.f32588k
            java.lang.Object r1 = Bj.h.getCOROUTINE_SUSPENDED()
            int r2 = r0.m
            r8 = 1
            if (r2 == 0) goto L34
            if (r2 != r8) goto L2c
            java.util.Iterator r12 = r0.f32587j
            kotlin.ResultKt.a(r13)
            goto Lbd
        L2c:
            java.lang.IllegalStateException r11 = new java.lang.IllegalStateException
            java.lang.String r12 = "call to 'resume' before 'invoke' with coroutine"
            r11.<init>(r12)
            throw r11
        L34:
            kotlin.ResultKt.a(r13)
            java.lang.Iterable r12 = (java.lang.Iterable) r12
            java.lang.String r13 = "<this>"
            kotlin.jvm.internal.Intrinsics.d(r12, r13)
            r4 = 20
            za.i.i(r4, r4)
            boolean r13 = r12 instanceof java.util.RandomAccess
            r7 = 0
            if (r13 == 0) goto L86
            boolean r13 = r12 instanceof java.util.List
            if (r13 == 0) goto L86
            java.util.List r12 = (java.util.List) r12
            int r13 = r12.size()
            int r2 = r13 / 20
            int r3 = r13 % 20
            if (r3 != 0) goto L5a
            r3 = r7
            goto L5b
        L5a:
            r3 = r8
        L5b:
            int r2 = r2 + r3
            java.util.ArrayList r3 = new java.util.ArrayList
            r3.<init>(r2)
            r2 = r7
        L62:
            if (r2 < 0) goto Lb9
            if (r2 >= r13) goto Lb9
            int r5 = r13 - r2
            if (r4 <= r5) goto L6b
            goto L6c
        L6b:
            r5 = r4
        L6c:
            java.util.ArrayList r6 = new java.util.ArrayList
            r6.<init>(r5)
            r9 = r7
        L72:
            if (r9 >= r5) goto L80
            int r10 = r9 + r2
            java.lang.Object r10 = r12.get(r10)
            r6.add(r10)
            int r9 = r9 + 1
            goto L72
        L80:
            r3.add(r6)
            int r2 = r2 + 20
            goto L62
        L86:
            java.util.ArrayList r13 = new java.util.ArrayList
            r13.<init>()
            java.util.Iterator r6 = r12.iterator()
            java.lang.String r12 = "iterator"
            kotlin.jvm.internal.Intrinsics.d(r6, r12)
            boolean r12 = r6.hasNext()
            if (r12 != 0) goto L9d
            kotlin.collections.r r12 = kotlin.collections.r.f50851a
            goto La8
        L9d:
            kotlin.collections.H r3 = new kotlin.collections.H
            r9 = 0
            r5 = r4
            r3.<init>(r4, r5, r6, r7, r8, r9)
            al.l r12 = androidx.room.I.p1(r3)
        La8:
            boolean r2 = r12.hasNext()
            if (r2 == 0) goto Lb8
            java.lang.Object r2 = r12.next()
            java.util.List r2 = (java.util.List) r2
            r13.add(r2)
            goto La8
        Lb8:
            r3 = r13
        Lb9:
            java.util.Iterator r12 = r3.iterator()
        Lbd:
            boolean r13 = r12.hasNext()
            if (r13 == 0) goto Ld4
            java.lang.Object r13 = r12.next()
            java.util.List r13 = (java.util.List) r13
            r0.f32587j = r12
            r0.m = r8
            java.lang.Object r13 = r11.W(r13, r0)
            if (r13 != r1) goto Lbd
            return r1
        Ld4:
            kotlin.Unit r11 = kotlin.Unit.INSTANCE
            return r11
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.auth.api.signin.internal.i.V(com.google.android.gms.auth.api.signin.internal.i, java.util.List, Cj.c):java.lang.Object");
    }

    public Drawable A(int i10) {
        int resourceId;
        Drawable d7;
        if (!((TypedArray) this.f28678c).hasValue(i10) || (resourceId = ((TypedArray) this.f28678c).getResourceId(i10, 0)) == 0) {
            return null;
        }
        C1255u a2 = C1255u.a();
        Context context = (Context) this.f28677b;
        synchronized (a2) {
            d7 = a2.f20607a.d(context, resourceId, true);
        }
        return d7;
    }

    public Typeface B(int i10, int i11, W w6) {
        int resourceId = ((TypedArray) this.f28678c).getResourceId(i10, 0);
        if (resourceId == 0) {
            return null;
        }
        if (((TypedValue) this.f28679d) == null) {
            this.f28679d = new TypedValue();
        }
        Context context = (Context) this.f28677b;
        TypedValue typedValue = (TypedValue) this.f28679d;
        ThreadLocal threadLocal = l.f6078a;
        if (context.isRestricted()) {
            return null;
        }
        return l.c(context, resourceId, typedValue, i11, w6, true, false);
    }

    public String C() {
        return (String) this.f28678c;
    }

    public Bundle D() {
        return (Bundle) this.f28679d;
    }

    public Set E() {
        return (Set) this.f28677b;
    }

    public BigDecimal F() {
        return (BigDecimal) this.f28677b;
    }

    public long G() {
        return ((C0.b) this.f28679d).f2200a.f2199d;
    }

    public boolean H() {
        String trim;
        ArrayDeque arrayDeque = (ArrayDeque) this.f28678c;
        if (((String) this.f28679d) == null) {
            if (!arrayDeque.isEmpty()) {
                String str = (String) arrayDeque.poll();
                str.getClass();
                this.f28679d = str;
                return true;
            }
            do {
                String readLine = ((BufferedReader) this.f28677b).readLine();
                this.f28679d = readLine;
                if (readLine == null) {
                    return false;
                }
                trim = readLine.trim();
                this.f28679d = trim;
            } while (trim.isEmpty());
        }
        return true;
    }

    public String I() {
        if (!H()) {
            throw new NoSuchElementException();
        }
        String str = (String) this.f28679d;
        this.f28679d = null;
        return str;
    }

    public void K() {
        ((TypedArray) this.f28678c).recycle();
    }

    public void L(InterfaceC0074s interfaceC0074s) {
        ((C0.b) this.f28679d).f2200a.f2198c = interfaceC0074s;
    }

    public void M(InterfaceC4633e interfaceC4633e) {
        ((C0.b) this.f28679d).f2200a.f2196a = interfaceC4633e;
    }

    public void N(t tVar) {
        ((C0.b) this.f28679d).f2200a.f2197b = tVar;
    }

    public void O(long j10) {
        ((C0.b) this.f28679d).f2200a.f2199d = j10;
    }

    public File S() {
        String str = (String) ((s) this.f28678c).get();
        String str2 = (String) ((s) this.f28679d).get();
        return new File(B.r(new StringBuilder(String.valueOf(str).length() + 1 + String.valueOf(str2).length() + 3), str, "/", str2, ".pb"));
    }

    public K7 T() {
        C2534s a2;
        H7 h72 = (H7) this.f28677b;
        if (h72 == null) {
            throw new GeneralSecurityException("Cannot build without parameters");
        }
        ECPoint eCPoint = (ECPoint) this.f28678c;
        if (eCPoint == null) {
            throw new GeneralSecurityException("Cannot build without public point");
        }
        AbstractC2434g6.a(eCPoint, h72.f31770b.f31666b.getCurve());
        U5 u52 = ((H7) this.f28677b).f31772d;
        U5 u53 = U5.f32081y;
        if (u52 != u53 && ((Integer) this.f28679d) == null) {
            throw new GeneralSecurityException("Cannot create key without ID requirement with parameters with ID requirement");
        }
        if (u52 == u53 && ((Integer) this.f28679d) != null) {
            throw new GeneralSecurityException("Cannot create key with ID requirement with parameters without ID requirement");
        }
        if (u52 == u53) {
            a2 = C6.f31571a;
        } else if (u52 == U5.f32080x || u52 == U5.f32079w) {
            a2 = C6.a(((Integer) this.f28679d).intValue());
        } else {
            if (u52 != U5.f32078v) {
                throw new IllegalStateException("Unknown EcdsaParameters.Variant: ".concat(((H7) this.f28677b).f31772d.f32084b));
            }
            a2 = C6.b(((Integer) this.f28679d).intValue());
        }
        return new K7((H7) this.f28677b, (ECPoint) this.f28678c, a2, (Integer) this.f28679d);
    }

    public f8 U() {
        C2534s a2;
        if (((d8) this.f28677b) == null) {
            throw new GeneralSecurityException("Cannot build without parameters");
        }
        BigInteger bigInteger = (BigInteger) this.f28678c;
        if (bigInteger == null) {
            throw new GeneralSecurityException("Cannot build without modulus");
        }
        int bitLength = bigInteger.bitLength();
        d8 d8Var = (d8) this.f28677b;
        int i10 = d8Var.f32256a;
        if (bitLength != i10) {
            StringBuilder sb2 = new StringBuilder(String.valueOf(bitLength).length() + 56 + String.valueOf(i10).length());
            sb2.append("Got modulus size ");
            sb2.append(bitLength);
            sb2.append(", but parameters requires modulus size ");
            sb2.append(i10);
            throw new GeneralSecurityException(sb2.toString());
        }
        U5 u52 = d8Var.f32258c;
        U5 u53 = U5.f32061K;
        if (u52 != u53 && ((Integer) this.f28679d) == null) {
            throw new GeneralSecurityException("Cannot create key without ID requirement with parameters with ID requirement");
        }
        if (u52 == u53 && ((Integer) this.f28679d) != null) {
            throw new GeneralSecurityException("Cannot create key with ID requirement with parameters without ID requirement");
        }
        if (u52 == u53) {
            a2 = C6.f31571a;
        } else if (u52 == U5.f32060J || u52 == U5.f32059I) {
            a2 = C6.a(((Integer) this.f28679d).intValue());
        } else {
            if (u52 != U5.f32058H) {
                throw new IllegalStateException("Unknown RsaSsaPssParameters.Variant: ".concat(String.valueOf(((d8) this.f28677b).f32258c)));
            }
            a2 = C6.b(((Integer) this.f28679d).intValue());
        }
        return new f8((d8) this.f28677b, (BigInteger) this.f28678c, a2, (Integer) this.f28679d);
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x00f8 A[Catch: Exception -> 0x00fe, TRY_LEAVE, TryCatch #0 {Exception -> 0x00fe, blocks: (B:11:0x002b, B:12:0x00f0, B:14:0x00f8), top: B:10:0x002b }] */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0038  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0027  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object W(java.util.List r14, Cj.c r15) {
        /*
            Method dump skipped, instructions count: 260
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.auth.api.signin.internal.i.W(java.util.List, Cj.c):java.lang.Object");
    }

    @Override // Q1.d
    public boolean a(Object obj) {
        if (obj instanceof Z6.b) {
            ((Z6.b) obj).a().f19153a = true;
        }
        switch (((V2.f) this.f28678c).f16457a) {
            case 16:
                break;
            default:
                ((List) obj).clear();
                break;
        }
        return ((Q1.f) this.f28679d).a(obj);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.google.android.gms.common.api.internal.RemoteCall
    public void accept(Object obj, Object obj2) {
        Account account = (Account) this.f28677b;
        String str = (String) this.f28678c;
        Bundle bundle = (Bundle) this.f28679d;
        U0 u02 = (U0) ((T0) obj).getService();
        W0 w02 = new W0((C4874j) obj2);
        Parcel H02 = u02.H0();
        AbstractC2078q.d(H02, w02);
        AbstractC2078q.c(H02, account);
        H02.writeString(str);
        AbstractC2078q.c(H02, bundle);
        u02.J0(1, H02);
    }

    @Override // Q1.d
    public Object b() {
        Object b7 = ((Q1.f) this.f28679d).b();
        if (b7 == null) {
            b7 = ((Z6.a) this.f28677b).create();
            if (Log.isLoggable("FactoryPools", 2)) {
                b7.getClass().toString();
            }
        }
        if (b7 instanceof Z6.b) {
            ((Z6.b) b7).a().f19153a = false;
        }
        return b7;
    }

    @Override // h0.InterfaceC3476c
    public void c(int i10, int i11, int i12) {
        ((LayoutNode) this.f28679d).N(i10, i11, i12);
    }

    @Override // h0.InterfaceC3476c
    public void d(int i10, int i11) {
        ((LayoutNode) this.f28679d).V(i10, i11);
    }

    @Override // h0.InterfaceC3476c
    public /* bridge */ /* synthetic */ void f(int i10, Object obj) {
    }

    @Override // L6.v
    public Bitmap g(BitmapFactory.Options options) {
        switch (this.f28676a) {
            case 8:
                return BitmapFactory.decodeStream(new Y6.a(Y6.c.c((ByteBuffer) this.f28677b)), null, options);
            default:
                return BitmapFactory.decodeFileDescriptor(((com.bumptech.glide.load.data.h) this.f28679d).e().getFileDescriptor(), null, options);
        }
    }

    @Override // wj.InterfaceC5121a
    public Object get() {
        yl.k kVar = (yl.k) ((A8.d) this.f28677b).get();
        K8.c logger = (K8.c) ((C4724c) this.f28678c).f54621a;
        String publicKey = (String) ((C4724c) this.f28679d).f54621a;
        Intrinsics.d(logger, "logger");
        Intrinsics.d(publicKey, "publicKey");
        return new O9.c(kVar, publicKey, logger);
    }

    @Override // h0.InterfaceC3476c
    public void h() {
        u0 u0Var = ((LayoutNode) this.f28677b).m;
        if (u0Var != null) {
            ((AndroidComposeView) u0Var).u();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x0033  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0023  */
    @Override // com.checkout.components.interfaces.component.ApmSubmitHandler
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object handleSubmissionCallbacks(java.lang.String r5, kotlin.coroutines.Continuation r6) {
        /*
            r4 = this;
            boolean r0 = r6 instanceof V7.o
            if (r0 == 0) goto L13
            r0 = r6
            V7.o r0 = (V7.o) r0
            int r1 = r0.m
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.m = r1
            goto L18
        L13:
            V7.o r0 = new V7.o
            r0.<init>(r4, r6)
        L18:
            java.lang.Object r6 = r0.f16863k
            java.lang.Object r1 = Bj.h.getCOROUTINE_SUSPENDED()
            int r2 = r0.m
            r3 = 1
            if (r2 == 0) goto L33
            if (r2 != r3) goto L2b
            java.lang.String r5 = r0.f16862j
            kotlin.ResultKt.a(r6)
            goto L41
        L2b:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            r5.<init>(r6)
            throw r5
        L33:
            kotlin.ResultKt.a(r6)
            r0.f16862j = r5
            r0.m = r3
            java.lang.Object r6 = r4.r(r5, r0)
            if (r6 != r1) goto L41
            return r1
        L41:
            java.lang.Boolean r6 = (java.lang.Boolean) r6
            r6.getClass()
            java.lang.Object r0 = r4.f28678c
            W7.a r0 = (W7.a) r0
            D.c r0 = r0.f17626e
            r0.invoke(r5)
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.auth.api.signin.internal.i.handleSubmissionCallbacks(java.lang.String, kotlin.coroutines.Continuation):java.lang.Object");
    }

    @Override // h0.InterfaceC3476c
    public Object i() {
        return this.f28679d;
    }

    /* JADX WARN: Code restructure failed: missing block: B:24:0x00bf, code lost:
    
        if (dl.J.C(r1, r5, r4) != r13) goto L32;
     */
    /* JADX WARN: Removed duplicated region for block: B:19:0x0088  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x008b  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0059  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0031  */
    @Override // com.checkout.components.interfaces.component.ApmSubmitHandler
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object invoke(java.lang.String r17, java.util.Map r18, boolean r19, kotlin.coroutines.Continuation r20) {
        /*
            Method dump skipped, instructions count: 197
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.auth.api.signin.internal.i.invoke(java.lang.String, java.util.Map, boolean, kotlin.coroutines.Continuation):java.lang.Object");
    }

    @Override // L6.v
    public void j() {
        int i10 = this.f28676a;
    }

    @Override // h0.InterfaceC3476c
    public void k(int i10, Object obj) {
        ((LayoutNode) this.f28679d).C(i10, (LayoutNode) obj);
    }

    @Override // L6.v
    public int l() {
        switch (this.f28676a) {
            case 8:
                List list = (List) this.f28678c;
                ByteBuffer c2 = Y6.c.c((ByteBuffer) this.f28677b);
                F6.f fVar = (F6.f) this.f28679d;
                if (c2 == null) {
                    return -1;
                }
                int size = list.size();
                for (int i10 = 0; i10 < size; i10++) {
                    try {
                        int a2 = ((C6.e) list.get(i10)).a(c2, fVar);
                        if (a2 != -1) {
                            return a2;
                        }
                    } finally {
                    }
                }
                return -1;
            default:
                List list2 = (List) this.f28678c;
                com.bumptech.glide.load.data.h hVar = (com.bumptech.glide.load.data.h) this.f28679d;
                F6.f fVar2 = (F6.f) this.f28677b;
                int size2 = list2.size();
                for (int i11 = 0; i11 < size2; i11++) {
                    C6.e eVar = (C6.e) list2.get(i11);
                    x xVar = null;
                    try {
                        x xVar2 = new x(new FileInputStream(hVar.e().getFileDescriptor()), fVar2);
                        try {
                            int d7 = eVar.d(xVar2, fVar2);
                            xVar2.release();
                            hVar.e();
                            if (d7 != -1) {
                                return d7;
                            }
                        } catch (Throwable th2) {
                            th = th2;
                            xVar = xVar2;
                            if (xVar != null) {
                                xVar.release();
                            }
                            hVar.e();
                            throw th;
                        }
                    } catch (Throwable th3) {
                        th = th3;
                    }
                }
                return -1;
        }
    }

    @Override // h0.InterfaceC3476c
    public void m(Object obj) {
        ((ArrayList) this.f28678c).add(this.f28679d);
        this.f28679d = obj;
    }

    @Override // h0.InterfaceC3476c
    public void n() {
        LayoutNode layoutNode = (LayoutNode) this.f28679d;
        C0871h0 c0871h0 = layoutNode.f20938E;
        if (!layoutNode.J()) {
            P0.a.a("onReuse is only expected on attached node");
        }
        q qVar = layoutNode.n;
        if (qVar != null) {
            View view = qVar.f55035b;
            if (view.getParent() != qVar) {
                qVar.addView(view);
            } else {
                qVar.f55039f.invoke();
            }
        }
        I i10 = layoutNode.f20940G;
        if (i10 != null) {
            i10.f(false);
        }
        layoutNode.f20966s = false;
        if (layoutNode.f20949P) {
            layoutNode.f20949P = false;
        } else {
            AbstractC4836q abstractC4836q = (F0) layoutNode.f20938E.f14819f;
            for (AbstractC4836q abstractC4836q2 = abstractC4836q; abstractC4836q2 != null; abstractC4836q2 = abstractC4836q2.f55002e) {
                if (abstractC4836q2.n) {
                    abstractC4836q2.F0();
                }
            }
            for (AbstractC4836q abstractC4836q3 = abstractC4836q; abstractC4836q3 != null; abstractC4836q3 = abstractC4836q3.f55002e) {
                if (abstractC4836q3.n) {
                    abstractC4836q3.H0();
                }
            }
            while (abstractC4836q != null) {
                if (abstractC4836q.n) {
                    abstractC4836q.B0();
                }
                abstractC4836q = abstractC4836q.f55002e;
            }
        }
        int i11 = layoutNode.f20951b;
        layoutNode.f20951b = AbstractC1115o.f19664a.addAndGet(1);
        u0 u0Var = layoutNode.m;
        if (u0Var != null) {
            AndroidComposeView androidComposeView = (AndroidComposeView) u0Var;
            androidComposeView.getLayoutNodes().g(i11);
            androidComposeView.getLayoutNodes().h(layoutNode.f20951b, layoutNode);
        }
        for (AbstractC4836q abstractC4836q4 = (AbstractC4836q) c0871h0.f14820g; abstractC4836q4 != null; abstractC4836q4 = abstractC4836q4.f55003f) {
            abstractC4836q4.A0();
        }
        c0871h0.o();
        if (c0871h0.n(8)) {
            layoutNode.H();
        }
        LayoutNode.b0(layoutNode);
        u0 u0Var2 = layoutNode.m;
        if (u0Var2 != null) {
            AndroidComposeView androidComposeView2 = (AndroidComposeView) u0Var2;
            u0.c cVar = androidComposeView2._autofillManager;
            if (cVar != null) {
                AndroidComposeView androidComposeView3 = cVar.f55287c;
                C4479d c4479d = cVar.f55285a;
                C5243A c5243a = cVar.f55292h;
                if (c5243a.e(i11)) {
                    c4479d.r(androidComposeView3, i11, false);
                }
                C1111k x10 = layoutNode.x();
                if (x10 != null && x10.f19655a.b(a1.v.f19726q)) {
                    c5243a.a(layoutNode.f20951b);
                    c4479d.r(androidComposeView3, layoutNode.f20951b, true);
                }
            }
            androidComposeView2.getRectManager().g(layoutNode, true);
        }
    }

    @Override // Q6.a
    public E o(E e10, C6.i iVar) {
        Drawable drawable = (Drawable) e10.get();
        if (drawable instanceof BitmapDrawable) {
            return ((C3.h) this.f28678c).o(C0577c.d((F6.a) this.f28677b, ((BitmapDrawable) drawable).getBitmap()), iVar);
        }
        if (drawable instanceof P6.c) {
            return ((Q6.c) this.f28679d).o(e10, iVar);
        }
        return null;
    }

    @Override // tc.InterfaceC4870f
    public void onComplete(Task task) {
        Eb.a aVar = (Eb.a) this.f28677b;
        String str = (String) this.f28678c;
        ScheduledFuture scheduledFuture = (ScheduledFuture) this.f28679d;
        synchronized (aVar.f4162a) {
            aVar.f4162a.remove(str);
        }
        scheduledFuture.cancel(false);
    }

    @Override // L6.v
    public ImageHeaderParser$ImageType p() {
        switch (this.f28676a) {
            case 8:
                return io.sentry.config.a.L((List) this.f28678c, Y6.c.c((ByteBuffer) this.f28677b));
            default:
                List list = (List) this.f28678c;
                com.bumptech.glide.load.data.h hVar = (com.bumptech.glide.load.data.h) this.f28679d;
                F6.f fVar = (F6.f) this.f28677b;
                int size = list.size();
                for (int i10 = 0; i10 < size; i10++) {
                    C6.e eVar = (C6.e) list.get(i10);
                    x xVar = null;
                    try {
                        x xVar2 = new x(new FileInputStream(hVar.e().getFileDescriptor()), fVar);
                        try {
                            ImageHeaderParser$ImageType c2 = eVar.c(xVar2);
                            xVar2.release();
                            hVar.e();
                            if (c2 != ImageHeaderParser$ImageType.UNKNOWN) {
                                return c2;
                            }
                        } catch (Throwable th2) {
                            th = th2;
                            xVar = xVar2;
                            if (xVar != null) {
                                xVar.release();
                            }
                            hVar.e();
                            throw th;
                        }
                    } catch (Throwable th3) {
                        th = th3;
                    }
                }
                return ImageHeaderParser$ImageType.UNKNOWN;
        }
    }

    @Override // h0.InterfaceC3476c
    public void q() {
        this.f28679d = ((ArrayList) this.f28678c).remove(r0.size() - 1);
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x0039  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x002b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object r(java.lang.String r17, Cj.c r18) {
        /*
            r16 = this;
            r0 = r16
            r1 = r18
            java.lang.Object r2 = r0.f28679d
            G8.o r2 = (G8.o) r2
            boolean r3 = r1 instanceof V7.r
            if (r3 == 0) goto L1b
            r3 = r1
            V7.r r3 = (V7.r) r3
            int r4 = r3.f16875l
            r5 = -2147483648(0xffffffff80000000, float:-0.0)
            r6 = r4 & r5
            if (r6 == 0) goto L1b
            int r4 = r4 - r5
            r3.f16875l = r4
            goto L20
        L1b:
            V7.r r3 = new V7.r
            r3.<init>(r0, r1)
        L20:
            java.lang.Object r1 = r3.f16873j
            java.lang.Object r4 = Bj.h.getCOROUTINE_SUSPENDED()
            int r5 = r3.f16875l
            r6 = 1
            if (r5 == 0) goto L39
            if (r5 != r6) goto L31
            kotlin.ResultKt.a(r1)
            goto L73
        L31:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r2 = "call to 'resume' before 'invoke' with coroutine"
            r1.<init>(r2)
            throw r1
        L39:
            kotlin.ResultKt.a(r1)
            java.lang.Object r1 = r0.f28677b
            kotlin.jvm.functions.Function0 r1 = (kotlin.jvm.functions.Function0) r1
            java.lang.Object r1 = r1.invoke()
            com.checkout.components.interfaces.api.PaymentMethodComponent r1 = (com.checkout.components.interfaces.api.PaymentMethodComponent) r1
            java.lang.Object r5 = r0.f28678c
            W7.a r5 = (W7.a) r5
            u8.c r5 = r5.f17622a
            K8.e r7 = K8.e.f9107e
            K8.f r8 = new K8.f
            r14 = 0
            r15 = 62
            r10 = 0
            r11 = 0
            r12 = 0
            r13 = 0
            r9 = r17
            r8.<init>(r9, r10, r11, r12, r13, r14, r15)
            r5.i(r7, r8)
            kotlin.jvm.functions.Function1 r5 = r2.f5628c
            if (r5 == 0) goto L66
            r5.invoke(r1)
        L66:
            kotlin.jvm.functions.Function2 r2 = r2.f5634i
            if (r2 == 0) goto L79
            r3.f16875l = r6
            java.lang.Object r1 = r2.invoke(r1, r3)
            if (r1 != r4) goto L73
            return r4
        L73:
            java.lang.Boolean r1 = (java.lang.Boolean) r1
            boolean r6 = r1.booleanValue()
        L79:
            java.lang.Boolean r1 = java.lang.Boolean.valueOf(r6)
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.auth.api.signin.internal.i.r(java.lang.String, Cj.c):java.lang.Object");
    }

    public void s(List list) {
        Iterator it = list.iterator();
        while (it.hasNext()) {
            J0 j02 = (J0) it.next();
            TileOverlayOptions tileOverlayOptions = new TileOverlayOptions();
            tileOverlayOptions.f30790d = j02.f23810b;
            float f6 = (float) j02.f23811c;
            boolean z5 = false;
            if (f6 >= BitmapDescriptorFactory.HUE_RED && f6 <= 1.0f) {
                z5 = true;
            }
            Preconditions.checkArgument(z5, "Transparency must be in the range [0..1]");
            tileOverlayOptions.f30791e = f6;
            tileOverlayOptions.f30789c = j02.f23812d;
            tileOverlayOptions.f30788b = j02.f23813e;
            String str = j02.f23809a;
            V0 v02 = new V0((C1658z) this.f28678c, str);
            tileOverlayOptions.f30787a = new lc.l(tileOverlayOptions, v02);
            ((HashMap) this.f28677b).put(str, new ci.T0(((C2914i0) this.f28679d).e(tileOverlayOptions)));
        }
    }

    public void t() {
        ((ArrayList) this.f28678c).clear();
        this.f28679d = this.f28677b;
        ((LayoutNode) this.f28677b).U();
    }

    public void u(p pVar, F f6) {
        k3.F[] fArr = (k3.F[]) this.f28678c;
        for (int i10 = 0; i10 < fArr.length; i10++) {
            f6.a();
            f6.d();
            k3.F B10 = pVar.B(f6.f13471d, 3);
            androidx.media3.common.b bVar = (androidx.media3.common.b) ((List) this.f28677b).get(i10);
            String str = bVar.n;
            y.i("Invalid closed caption MIME type provided: %s", str, "application/cea-608".equals(str) || "application/cea-708".equals(str));
            String str2 = bVar.f21797a;
            if (str2 == null) {
                f6.d();
                str2 = f6.f13472e;
            }
            C5387m c5387m = new C5387m();
            c5387m.f58915a = str2;
            c5387m.f58926l = z2.E.p("video/mp2t");
            c5387m.m = z2.E.p(str);
            c5387m.f58919e = bVar.f21801e;
            c5387m.f58918d = bVar.f21800d;
            c5387m.f58910J = bVar.f21791K;
            c5387m.f58928p = bVar.f21811q;
            B.A(c5387m, B10);
            fArr[i10] = B10;
        }
    }

    public InterfaceC0074s v() {
        return ((C0.b) this.f28679d).f2200a.f2198c;
    }

    public String w() {
        return (String) this.f28679d;
    }

    public ColorStateList x(int i10) {
        int resourceId;
        ColorStateList e10;
        TypedArray typedArray = (TypedArray) this.f28678c;
        return (!typedArray.hasValue(i10) || (resourceId = typedArray.getResourceId(i10, 0)) == 0 || (e10 = F1.b.e((Context) this.f28677b, resourceId)) == null) ? typedArray.getColorStateList(i10) : e10;
    }

    public Currency y() {
        return (Currency) this.f28678c;
    }

    public Drawable z(int i10) {
        int resourceId;
        TypedArray typedArray = (TypedArray) this.f28678c;
        return (!typedArray.hasValue(i10) || (resourceId = typedArray.getResourceId(i10, 0)) == 0) ? typedArray.getDrawable(i10) : Hf.c.D((Context) this.f28677b, resourceId);
    }

    public /* synthetic */ i(Object obj, Object obj2, Object obj3, int i10) {
        this.f28676a = i10;
        this.f28677b = obj;
        this.f28678c = obj2;
        this.f28679d = obj3;
    }

    public /* synthetic */ i(Object obj, Object obj2, Object obj3, Object obj4, int i10) {
        this.f28676a = i10;
        this.f28677b = obj2;
        this.f28678c = obj3;
        this.f28679d = obj4;
    }

    public i(U9.c supportedTypesRepository, O7.g paymentStateManager, O8.a resourceProvider) {
        this.f28676a = 3;
        Intrinsics.d(supportedTypesRepository, "supportedTypesRepository");
        Intrinsics.d(paymentStateManager, "paymentStateManager");
        Intrinsics.d(resourceProvider, "resourceProvider");
        this.f28677b = supportedTypesRepository;
        this.f28678c = paymentStateManager;
        this.f28679d = resourceProvider;
    }

    public i(Context context, int i10) {
        this.f28676a = i10;
        switch (i10) {
            case 20:
                this.f28677b = context.getApplicationContext();
                this.f28678c = n5.d.f52151a;
                this.f28679d = new n5.j();
                break;
            default:
                Storage storage = Storage.getInstance(context);
                this.f28677b = storage;
                this.f28678c = storage.getSavedDefaultGoogleSignInAccount();
                this.f28679d = storage.getSavedDefaultGoogleSignInOptions();
                break;
        }
    }

    public i(final V v10, final String str) {
        this.f28676a = 25;
        this.f28677b = C3937e.f50045e;
        final int i10 = 1;
        this.f28678c = Vb.c.K(new s(this) { // from class: com.google.android.gms.internal.measurement.a6

            /* renamed from: b, reason: collision with root package name */
            public final /* synthetic */ com.google.android.gms.auth.api.signin.internal.i f30135b;

            {
                this.f30135b = this;
            }

            /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
            @Override // gd.s
            public final Object get() {
                long j10;
                char c2;
                long j11;
                long j12;
                char c4;
                long j13;
                char c10;
                long j14;
                char c11;
                long j15;
                long j16;
                char c12;
                char c13;
                int i11 = i10;
                Serializable serializable = v10;
                com.google.android.gms.auth.api.signin.internal.i iVar = this.f30135b;
                switch (i11) {
                    case 0:
                        int i12 = AbstractC3755c.f47127a;
                        int i13 = C3757e.f47134a;
                        C3756d c14 = new C3756d().c(((String) serializable).getBytes());
                        ByteBuffer byteBuffer = c14.f47128a;
                        byteBuffer.put((byte) 0);
                        if (byteBuffer.remaining() < 8) {
                            c14.a();
                        }
                        C3756d c15 = c14.c("".getBytes());
                        c15.a();
                        ByteBuffer byteBuffer2 = c15.f47128a;
                        byteBuffer2.flip();
                        if (byteBuffer2.remaining() > 0) {
                            c15.f47133f = byteBuffer2.remaining() + c15.f47133f;
                            long j17 = 0;
                            switch (byteBuffer2.remaining()) {
                                case 1:
                                    j10 = 0;
                                    j16 = j10 ^ (byteBuffer2.get(0) & 255);
                                    c15.f47131d = (Long.rotateLeft(j16 * (-8663945395140668459L), 31) * 5545529020109919103L) ^ c15.f47131d;
                                    c15.f47132e ^= Long.rotateLeft(j17 * 5545529020109919103L, 33) * (-8663945395140668459L);
                                    byteBuffer2.position(byteBuffer2.limit());
                                    break;
                                case 2:
                                    c2 = '\b';
                                    j11 = 0;
                                    j10 = j11 ^ ((byteBuffer2.get(1) & 255) << c2);
                                    j16 = j10 ^ (byteBuffer2.get(0) & 255);
                                    c15.f47131d = (Long.rotateLeft(j16 * (-8663945395140668459L), 31) * 5545529020109919103L) ^ c15.f47131d;
                                    c15.f47132e ^= Long.rotateLeft(j17 * 5545529020109919103L, 33) * (-8663945395140668459L);
                                    byteBuffer2.position(byteBuffer2.limit());
                                    break;
                                case 3:
                                    c2 = '\b';
                                    j12 = 0;
                                    j11 = j12 ^ ((byteBuffer2.get(2) & 255) << 16);
                                    j10 = j11 ^ ((byteBuffer2.get(1) & 255) << c2);
                                    j16 = j10 ^ (byteBuffer2.get(0) & 255);
                                    c15.f47131d = (Long.rotateLeft(j16 * (-8663945395140668459L), 31) * 5545529020109919103L) ^ c15.f47131d;
                                    c15.f47132e ^= Long.rotateLeft(j17 * 5545529020109919103L, 33) * (-8663945395140668459L);
                                    byteBuffer2.position(byteBuffer2.limit());
                                    break;
                                case 4:
                                    c2 = '\b';
                                    c4 = 24;
                                    j13 = 0;
                                    j12 = j13 ^ ((byteBuffer2.get(3) & 255) << c4);
                                    j11 = j12 ^ ((byteBuffer2.get(2) & 255) << 16);
                                    j10 = j11 ^ ((byteBuffer2.get(1) & 255) << c2);
                                    j16 = j10 ^ (byteBuffer2.get(0) & 255);
                                    c15.f47131d = (Long.rotateLeft(j16 * (-8663945395140668459L), 31) * 5545529020109919103L) ^ c15.f47131d;
                                    c15.f47132e ^= Long.rotateLeft(j17 * 5545529020109919103L, 33) * (-8663945395140668459L);
                                    byteBuffer2.position(byteBuffer2.limit());
                                    break;
                                case 5:
                                    c2 = '\b';
                                    c10 = ' ';
                                    c4 = 24;
                                    j14 = 0;
                                    j13 = j14 ^ ((byteBuffer2.get(4) & 255) << c10);
                                    j12 = j13 ^ ((byteBuffer2.get(3) & 255) << c4);
                                    j11 = j12 ^ ((byteBuffer2.get(2) & 255) << 16);
                                    j10 = j11 ^ ((byteBuffer2.get(1) & 255) << c2);
                                    j16 = j10 ^ (byteBuffer2.get(0) & 255);
                                    c15.f47131d = (Long.rotateLeft(j16 * (-8663945395140668459L), 31) * 5545529020109919103L) ^ c15.f47131d;
                                    c15.f47132e ^= Long.rotateLeft(j17 * 5545529020109919103L, 33) * (-8663945395140668459L);
                                    byteBuffer2.position(byteBuffer2.limit());
                                    break;
                                case 6:
                                    c11 = 24;
                                    c10 = ' ';
                                    j15 = 0;
                                    c2 = '\b';
                                    c4 = c11;
                                    j14 = ((byteBuffer2.get(5) & 255) << 40) ^ j15;
                                    j13 = j14 ^ ((byteBuffer2.get(4) & 255) << c10);
                                    j12 = j13 ^ ((byteBuffer2.get(3) & 255) << c4);
                                    j11 = j12 ^ ((byteBuffer2.get(2) & 255) << 16);
                                    j10 = j11 ^ ((byteBuffer2.get(1) & 255) << c2);
                                    j16 = j10 ^ (byteBuffer2.get(0) & 255);
                                    c15.f47131d = (Long.rotateLeft(j16 * (-8663945395140668459L), 31) * 5545529020109919103L) ^ c15.f47131d;
                                    c15.f47132e ^= Long.rotateLeft(j17 * 5545529020109919103L, 33) * (-8663945395140668459L);
                                    byteBuffer2.position(byteBuffer2.limit());
                                    break;
                                case 7:
                                    c11 = 24;
                                    c10 = ' ';
                                    j15 = (byteBuffer2.get(6) & 255) << 48;
                                    c2 = '\b';
                                    c4 = c11;
                                    j14 = ((byteBuffer2.get(5) & 255) << 40) ^ j15;
                                    j13 = j14 ^ ((byteBuffer2.get(4) & 255) << c10);
                                    j12 = j13 ^ ((byteBuffer2.get(3) & 255) << c4);
                                    j11 = j12 ^ ((byteBuffer2.get(2) & 255) << 16);
                                    j10 = j11 ^ ((byteBuffer2.get(1) & 255) << c2);
                                    j16 = j10 ^ (byteBuffer2.get(0) & 255);
                                    c15.f47131d = (Long.rotateLeft(j16 * (-8663945395140668459L), 31) * 5545529020109919103L) ^ c15.f47131d;
                                    c15.f47132e ^= Long.rotateLeft(j17 * 5545529020109919103L, 33) * (-8663945395140668459L);
                                    byteBuffer2.position(byteBuffer2.limit());
                                    break;
                                case 8:
                                    j16 = byteBuffer2.getLong();
                                    c15.f47131d = (Long.rotateLeft(j16 * (-8663945395140668459L), 31) * 5545529020109919103L) ^ c15.f47131d;
                                    c15.f47132e ^= Long.rotateLeft(j17 * 5545529020109919103L, 33) * (-8663945395140668459L);
                                    byteBuffer2.position(byteBuffer2.limit());
                                    break;
                                case 9:
                                    j17 ^= byteBuffer2.get(8) & 255;
                                    j16 = byteBuffer2.getLong();
                                    c15.f47131d = (Long.rotateLeft(j16 * (-8663945395140668459L), 31) * 5545529020109919103L) ^ c15.f47131d;
                                    c15.f47132e ^= Long.rotateLeft(j17 * 5545529020109919103L, 33) * (-8663945395140668459L);
                                    byteBuffer2.position(byteBuffer2.limit());
                                    break;
                                case 10:
                                    j17 ^= (byteBuffer2.get(9) & 255) << 8;
                                    j17 ^= byteBuffer2.get(8) & 255;
                                    j16 = byteBuffer2.getLong();
                                    c15.f47131d = (Long.rotateLeft(j16 * (-8663945395140668459L), 31) * 5545529020109919103L) ^ c15.f47131d;
                                    c15.f47132e ^= Long.rotateLeft(j17 * 5545529020109919103L, 33) * (-8663945395140668459L);
                                    byteBuffer2.position(byteBuffer2.limit());
                                    break;
                                case 11:
                                    j17 ^= (byteBuffer2.get(10) & 255) << 16;
                                    j17 ^= (byteBuffer2.get(9) & 255) << 8;
                                    j17 ^= byteBuffer2.get(8) & 255;
                                    j16 = byteBuffer2.getLong();
                                    c15.f47131d = (Long.rotateLeft(j16 * (-8663945395140668459L), 31) * 5545529020109919103L) ^ c15.f47131d;
                                    c15.f47132e ^= Long.rotateLeft(j17 * 5545529020109919103L, 33) * (-8663945395140668459L);
                                    byteBuffer2.position(byteBuffer2.limit());
                                    break;
                                case 12:
                                    c12 = 24;
                                    j17 ^= (byteBuffer2.get(11) & 255) << c12;
                                    j17 ^= (byteBuffer2.get(10) & 255) << 16;
                                    j17 ^= (byteBuffer2.get(9) & 255) << 8;
                                    j17 ^= byteBuffer2.get(8) & 255;
                                    j16 = byteBuffer2.getLong();
                                    c15.f47131d = (Long.rotateLeft(j16 * (-8663945395140668459L), 31) * 5545529020109919103L) ^ c15.f47131d;
                                    c15.f47132e ^= Long.rotateLeft(j17 * 5545529020109919103L, 33) * (-8663945395140668459L);
                                    byteBuffer2.position(byteBuffer2.limit());
                                    break;
                                case 13:
                                    c12 = 24;
                                    c13 = ' ';
                                    j17 ^= (byteBuffer2.get(12) & 255) << c13;
                                    j17 ^= (byteBuffer2.get(11) & 255) << c12;
                                    j17 ^= (byteBuffer2.get(10) & 255) << 16;
                                    j17 ^= (byteBuffer2.get(9) & 255) << 8;
                                    j17 ^= byteBuffer2.get(8) & 255;
                                    j16 = byteBuffer2.getLong();
                                    c15.f47131d = (Long.rotateLeft(j16 * (-8663945395140668459L), 31) * 5545529020109919103L) ^ c15.f47131d;
                                    c15.f47132e ^= Long.rotateLeft(j17 * 5545529020109919103L, 33) * (-8663945395140668459L);
                                    byteBuffer2.position(byteBuffer2.limit());
                                    break;
                                case 14:
                                    c12 = 24;
                                    c13 = ' ';
                                    j17 ^= (byteBuffer2.get(13) & 255) << 40;
                                    j17 ^= (byteBuffer2.get(12) & 255) << c13;
                                    j17 ^= (byteBuffer2.get(11) & 255) << c12;
                                    j17 ^= (byteBuffer2.get(10) & 255) << 16;
                                    j17 ^= (byteBuffer2.get(9) & 255) << 8;
                                    j17 ^= byteBuffer2.get(8) & 255;
                                    j16 = byteBuffer2.getLong();
                                    c15.f47131d = (Long.rotateLeft(j16 * (-8663945395140668459L), 31) * 5545529020109919103L) ^ c15.f47131d;
                                    c15.f47132e ^= Long.rotateLeft(j17 * 5545529020109919103L, 33) * (-8663945395140668459L);
                                    byteBuffer2.position(byteBuffer2.limit());
                                    break;
                                case 15:
                                    j17 = (byteBuffer2.get(14) & 255) << 48;
                                    c12 = 24;
                                    c13 = ' ';
                                    j17 ^= (byteBuffer2.get(13) & 255) << 40;
                                    j17 ^= (byteBuffer2.get(12) & 255) << c13;
                                    j17 ^= (byteBuffer2.get(11) & 255) << c12;
                                    j17 ^= (byteBuffer2.get(10) & 255) << 16;
                                    j17 ^= (byteBuffer2.get(9) & 255) << 8;
                                    j17 ^= byteBuffer2.get(8) & 255;
                                    j16 = byteBuffer2.getLong();
                                    c15.f47131d = (Long.rotateLeft(j16 * (-8663945395140668459L), 31) * 5545529020109919103L) ^ c15.f47131d;
                                    c15.f47132e ^= Long.rotateLeft(j17 * 5545529020109919103L, 33) * (-8663945395140668459L);
                                    byteBuffer2.position(byteBuffer2.limit());
                                    break;
                                default:
                                    throw new AssertionError("Should never get here.");
                            }
                        }
                        long j18 = c15.f47131d;
                        long j19 = c15.f47133f;
                        long j20 = j18 ^ j19;
                        long j21 = j19 ^ c15.f47132e;
                        long j22 = j20 + j21;
                        long j23 = j21 + j22;
                        long j24 = (j22 ^ (j22 >>> 33)) * (-49064778989728563L);
                        long j25 = (j24 ^ (j24 >>> 33)) * (-4265267296055464877L);
                        long j26 = (j23 ^ (j23 >>> 33)) * (-49064778989728563L);
                        long j27 = (j26 ^ (j26 >>> 33)) * (-4265267296055464877L);
                        long j28 = (j27 >>> 33) ^ j27;
                        long j29 = (j25 ^ (j25 >>> 33)) + j28;
                        c15.f47131d = j29;
                        c15.f47132e = j28 + j29;
                        byte[] array = ByteBuffer.wrap(new byte[16]).order(ByteOrder.LITTLE_ENDIAN).putLong(c15.f47131d).putLong(c15.f47132e).array();
                        char[] cArr = AbstractC3754b.f47126a;
                        new C3753a(array);
                        return ((C3935c) iVar.f28677b).d((byte[]) array.clone());
                    default:
                        return ((C3935c) iVar.f28677b).d(((V) serializable).A());
                }
            }
        });
        final int i11 = 0;
        this.f28679d = Vb.c.K(new s(this) { // from class: com.google.android.gms.internal.measurement.a6

            /* renamed from: b, reason: collision with root package name */
            public final /* synthetic */ com.google.android.gms.auth.api.signin.internal.i f30135b;

            {
                this.f30135b = this;
            }

            /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
            @Override // gd.s
            public final Object get() {
                long j10;
                char c2;
                long j11;
                long j12;
                char c4;
                long j13;
                char c10;
                long j14;
                char c11;
                long j15;
                long j16;
                char c12;
                char c13;
                int i112 = i11;
                Serializable serializable = str;
                com.google.android.gms.auth.api.signin.internal.i iVar = this.f30135b;
                switch (i112) {
                    case 0:
                        int i12 = AbstractC3755c.f47127a;
                        int i13 = C3757e.f47134a;
                        C3756d c14 = new C3756d().c(((String) serializable).getBytes());
                        ByteBuffer byteBuffer = c14.f47128a;
                        byteBuffer.put((byte) 0);
                        if (byteBuffer.remaining() < 8) {
                            c14.a();
                        }
                        C3756d c15 = c14.c("".getBytes());
                        c15.a();
                        ByteBuffer byteBuffer2 = c15.f47128a;
                        byteBuffer2.flip();
                        if (byteBuffer2.remaining() > 0) {
                            c15.f47133f = byteBuffer2.remaining() + c15.f47133f;
                            long j17 = 0;
                            switch (byteBuffer2.remaining()) {
                                case 1:
                                    j10 = 0;
                                    j16 = j10 ^ (byteBuffer2.get(0) & 255);
                                    c15.f47131d = (Long.rotateLeft(j16 * (-8663945395140668459L), 31) * 5545529020109919103L) ^ c15.f47131d;
                                    c15.f47132e ^= Long.rotateLeft(j17 * 5545529020109919103L, 33) * (-8663945395140668459L);
                                    byteBuffer2.position(byteBuffer2.limit());
                                    break;
                                case 2:
                                    c2 = '\b';
                                    j11 = 0;
                                    j10 = j11 ^ ((byteBuffer2.get(1) & 255) << c2);
                                    j16 = j10 ^ (byteBuffer2.get(0) & 255);
                                    c15.f47131d = (Long.rotateLeft(j16 * (-8663945395140668459L), 31) * 5545529020109919103L) ^ c15.f47131d;
                                    c15.f47132e ^= Long.rotateLeft(j17 * 5545529020109919103L, 33) * (-8663945395140668459L);
                                    byteBuffer2.position(byteBuffer2.limit());
                                    break;
                                case 3:
                                    c2 = '\b';
                                    j12 = 0;
                                    j11 = j12 ^ ((byteBuffer2.get(2) & 255) << 16);
                                    j10 = j11 ^ ((byteBuffer2.get(1) & 255) << c2);
                                    j16 = j10 ^ (byteBuffer2.get(0) & 255);
                                    c15.f47131d = (Long.rotateLeft(j16 * (-8663945395140668459L), 31) * 5545529020109919103L) ^ c15.f47131d;
                                    c15.f47132e ^= Long.rotateLeft(j17 * 5545529020109919103L, 33) * (-8663945395140668459L);
                                    byteBuffer2.position(byteBuffer2.limit());
                                    break;
                                case 4:
                                    c2 = '\b';
                                    c4 = 24;
                                    j13 = 0;
                                    j12 = j13 ^ ((byteBuffer2.get(3) & 255) << c4);
                                    j11 = j12 ^ ((byteBuffer2.get(2) & 255) << 16);
                                    j10 = j11 ^ ((byteBuffer2.get(1) & 255) << c2);
                                    j16 = j10 ^ (byteBuffer2.get(0) & 255);
                                    c15.f47131d = (Long.rotateLeft(j16 * (-8663945395140668459L), 31) * 5545529020109919103L) ^ c15.f47131d;
                                    c15.f47132e ^= Long.rotateLeft(j17 * 5545529020109919103L, 33) * (-8663945395140668459L);
                                    byteBuffer2.position(byteBuffer2.limit());
                                    break;
                                case 5:
                                    c2 = '\b';
                                    c10 = ' ';
                                    c4 = 24;
                                    j14 = 0;
                                    j13 = j14 ^ ((byteBuffer2.get(4) & 255) << c10);
                                    j12 = j13 ^ ((byteBuffer2.get(3) & 255) << c4);
                                    j11 = j12 ^ ((byteBuffer2.get(2) & 255) << 16);
                                    j10 = j11 ^ ((byteBuffer2.get(1) & 255) << c2);
                                    j16 = j10 ^ (byteBuffer2.get(0) & 255);
                                    c15.f47131d = (Long.rotateLeft(j16 * (-8663945395140668459L), 31) * 5545529020109919103L) ^ c15.f47131d;
                                    c15.f47132e ^= Long.rotateLeft(j17 * 5545529020109919103L, 33) * (-8663945395140668459L);
                                    byteBuffer2.position(byteBuffer2.limit());
                                    break;
                                case 6:
                                    c11 = 24;
                                    c10 = ' ';
                                    j15 = 0;
                                    c2 = '\b';
                                    c4 = c11;
                                    j14 = ((byteBuffer2.get(5) & 255) << 40) ^ j15;
                                    j13 = j14 ^ ((byteBuffer2.get(4) & 255) << c10);
                                    j12 = j13 ^ ((byteBuffer2.get(3) & 255) << c4);
                                    j11 = j12 ^ ((byteBuffer2.get(2) & 255) << 16);
                                    j10 = j11 ^ ((byteBuffer2.get(1) & 255) << c2);
                                    j16 = j10 ^ (byteBuffer2.get(0) & 255);
                                    c15.f47131d = (Long.rotateLeft(j16 * (-8663945395140668459L), 31) * 5545529020109919103L) ^ c15.f47131d;
                                    c15.f47132e ^= Long.rotateLeft(j17 * 5545529020109919103L, 33) * (-8663945395140668459L);
                                    byteBuffer2.position(byteBuffer2.limit());
                                    break;
                                case 7:
                                    c11 = 24;
                                    c10 = ' ';
                                    j15 = (byteBuffer2.get(6) & 255) << 48;
                                    c2 = '\b';
                                    c4 = c11;
                                    j14 = ((byteBuffer2.get(5) & 255) << 40) ^ j15;
                                    j13 = j14 ^ ((byteBuffer2.get(4) & 255) << c10);
                                    j12 = j13 ^ ((byteBuffer2.get(3) & 255) << c4);
                                    j11 = j12 ^ ((byteBuffer2.get(2) & 255) << 16);
                                    j10 = j11 ^ ((byteBuffer2.get(1) & 255) << c2);
                                    j16 = j10 ^ (byteBuffer2.get(0) & 255);
                                    c15.f47131d = (Long.rotateLeft(j16 * (-8663945395140668459L), 31) * 5545529020109919103L) ^ c15.f47131d;
                                    c15.f47132e ^= Long.rotateLeft(j17 * 5545529020109919103L, 33) * (-8663945395140668459L);
                                    byteBuffer2.position(byteBuffer2.limit());
                                    break;
                                case 8:
                                    j16 = byteBuffer2.getLong();
                                    c15.f47131d = (Long.rotateLeft(j16 * (-8663945395140668459L), 31) * 5545529020109919103L) ^ c15.f47131d;
                                    c15.f47132e ^= Long.rotateLeft(j17 * 5545529020109919103L, 33) * (-8663945395140668459L);
                                    byteBuffer2.position(byteBuffer2.limit());
                                    break;
                                case 9:
                                    j17 ^= byteBuffer2.get(8) & 255;
                                    j16 = byteBuffer2.getLong();
                                    c15.f47131d = (Long.rotateLeft(j16 * (-8663945395140668459L), 31) * 5545529020109919103L) ^ c15.f47131d;
                                    c15.f47132e ^= Long.rotateLeft(j17 * 5545529020109919103L, 33) * (-8663945395140668459L);
                                    byteBuffer2.position(byteBuffer2.limit());
                                    break;
                                case 10:
                                    j17 ^= (byteBuffer2.get(9) & 255) << 8;
                                    j17 ^= byteBuffer2.get(8) & 255;
                                    j16 = byteBuffer2.getLong();
                                    c15.f47131d = (Long.rotateLeft(j16 * (-8663945395140668459L), 31) * 5545529020109919103L) ^ c15.f47131d;
                                    c15.f47132e ^= Long.rotateLeft(j17 * 5545529020109919103L, 33) * (-8663945395140668459L);
                                    byteBuffer2.position(byteBuffer2.limit());
                                    break;
                                case 11:
                                    j17 ^= (byteBuffer2.get(10) & 255) << 16;
                                    j17 ^= (byteBuffer2.get(9) & 255) << 8;
                                    j17 ^= byteBuffer2.get(8) & 255;
                                    j16 = byteBuffer2.getLong();
                                    c15.f47131d = (Long.rotateLeft(j16 * (-8663945395140668459L), 31) * 5545529020109919103L) ^ c15.f47131d;
                                    c15.f47132e ^= Long.rotateLeft(j17 * 5545529020109919103L, 33) * (-8663945395140668459L);
                                    byteBuffer2.position(byteBuffer2.limit());
                                    break;
                                case 12:
                                    c12 = 24;
                                    j17 ^= (byteBuffer2.get(11) & 255) << c12;
                                    j17 ^= (byteBuffer2.get(10) & 255) << 16;
                                    j17 ^= (byteBuffer2.get(9) & 255) << 8;
                                    j17 ^= byteBuffer2.get(8) & 255;
                                    j16 = byteBuffer2.getLong();
                                    c15.f47131d = (Long.rotateLeft(j16 * (-8663945395140668459L), 31) * 5545529020109919103L) ^ c15.f47131d;
                                    c15.f47132e ^= Long.rotateLeft(j17 * 5545529020109919103L, 33) * (-8663945395140668459L);
                                    byteBuffer2.position(byteBuffer2.limit());
                                    break;
                                case 13:
                                    c12 = 24;
                                    c13 = ' ';
                                    j17 ^= (byteBuffer2.get(12) & 255) << c13;
                                    j17 ^= (byteBuffer2.get(11) & 255) << c12;
                                    j17 ^= (byteBuffer2.get(10) & 255) << 16;
                                    j17 ^= (byteBuffer2.get(9) & 255) << 8;
                                    j17 ^= byteBuffer2.get(8) & 255;
                                    j16 = byteBuffer2.getLong();
                                    c15.f47131d = (Long.rotateLeft(j16 * (-8663945395140668459L), 31) * 5545529020109919103L) ^ c15.f47131d;
                                    c15.f47132e ^= Long.rotateLeft(j17 * 5545529020109919103L, 33) * (-8663945395140668459L);
                                    byteBuffer2.position(byteBuffer2.limit());
                                    break;
                                case 14:
                                    c12 = 24;
                                    c13 = ' ';
                                    j17 ^= (byteBuffer2.get(13) & 255) << 40;
                                    j17 ^= (byteBuffer2.get(12) & 255) << c13;
                                    j17 ^= (byteBuffer2.get(11) & 255) << c12;
                                    j17 ^= (byteBuffer2.get(10) & 255) << 16;
                                    j17 ^= (byteBuffer2.get(9) & 255) << 8;
                                    j17 ^= byteBuffer2.get(8) & 255;
                                    j16 = byteBuffer2.getLong();
                                    c15.f47131d = (Long.rotateLeft(j16 * (-8663945395140668459L), 31) * 5545529020109919103L) ^ c15.f47131d;
                                    c15.f47132e ^= Long.rotateLeft(j17 * 5545529020109919103L, 33) * (-8663945395140668459L);
                                    byteBuffer2.position(byteBuffer2.limit());
                                    break;
                                case 15:
                                    j17 = (byteBuffer2.get(14) & 255) << 48;
                                    c12 = 24;
                                    c13 = ' ';
                                    j17 ^= (byteBuffer2.get(13) & 255) << 40;
                                    j17 ^= (byteBuffer2.get(12) & 255) << c13;
                                    j17 ^= (byteBuffer2.get(11) & 255) << c12;
                                    j17 ^= (byteBuffer2.get(10) & 255) << 16;
                                    j17 ^= (byteBuffer2.get(9) & 255) << 8;
                                    j17 ^= byteBuffer2.get(8) & 255;
                                    j16 = byteBuffer2.getLong();
                                    c15.f47131d = (Long.rotateLeft(j16 * (-8663945395140668459L), 31) * 5545529020109919103L) ^ c15.f47131d;
                                    c15.f47132e ^= Long.rotateLeft(j17 * 5545529020109919103L, 33) * (-8663945395140668459L);
                                    byteBuffer2.position(byteBuffer2.limit());
                                    break;
                                default:
                                    throw new AssertionError("Should never get here.");
                            }
                        }
                        long j18 = c15.f47131d;
                        long j19 = c15.f47133f;
                        long j20 = j18 ^ j19;
                        long j21 = j19 ^ c15.f47132e;
                        long j22 = j20 + j21;
                        long j23 = j21 + j22;
                        long j24 = (j22 ^ (j22 >>> 33)) * (-49064778989728563L);
                        long j25 = (j24 ^ (j24 >>> 33)) * (-4265267296055464877L);
                        long j26 = (j23 ^ (j23 >>> 33)) * (-49064778989728563L);
                        long j27 = (j26 ^ (j26 >>> 33)) * (-4265267296055464877L);
                        long j28 = (j27 >>> 33) ^ j27;
                        long j29 = (j25 ^ (j25 >>> 33)) + j28;
                        c15.f47131d = j29;
                        c15.f47132e = j28 + j29;
                        byte[] array = ByteBuffer.wrap(new byte[16]).order(ByteOrder.LITTLE_ENDIAN).putLong(c15.f47131d).putLong(c15.f47132e).array();
                        char[] cArr = AbstractC3754b.f47126a;
                        new C3753a(array);
                        return ((C3935c) iVar.f28677b).d((byte[]) array.clone());
                    default:
                        return ((C3935c) iVar.f28677b).d(((V) serializable).A());
                }
            }
        });
    }

    public i(C2446i0 c2446i0, E3 e32, C2446i0 c2446i02) {
        this.f28676a = 26;
        this.f28678c = c2446i0;
        this.f28679d = e32;
        this.f28677b = c2446i02;
        if (f28675f == null) {
            Timer timer = new Timer();
            f28675f = timer;
            timer.schedule(new Ca.j(1, this), 30000L, 30000L);
        }
    }

    public i(C1658z c1658z) {
        this.f28676a = 22;
        this.f28677b = new HashMap();
        this.f28678c = c1658z;
    }

    public i(Collection collection) {
        this.f28676a = 17;
        String uuid = UUID.randomUUID().toString();
        Intrinsics.c(uuid, "randomUUID().toString()");
        Qj.g gVar = new Qj.g(43, 128, 1);
        Oj.d dVar = Oj.e.f11472a;
        try {
            int L10 = Vb.c.L(gVar);
            List plus = CollectionsKt.plus(CollectionsKt.plus(CollectionsKt.plus(CollectionsKt.plus(CollectionsKt.h0(CollectionsKt.g0(new Qj.c('a', 'z'), new Qj.c('A', 'Z')), new Qj.c('0', '9')), '-'), '.'), '_'), '~');
            ArrayList arrayList = new ArrayList(L10);
            for (int i10 = 0; i10 < L10; i10++) {
                List list = plus;
                Oj.d dVar2 = Oj.e.f11472a;
                Intrinsics.d(list, "<this>");
                if (!list.isEmpty()) {
                    Character ch2 = (Character) CollectionsKt.G(list, Oj.e.f11473b.c(list.size()));
                    ch2.getClass();
                    arrayList.add(ch2);
                } else {
                    throw new NoSuchElementException("Collection is empty.");
                }
            }
            String codeVerifier = CollectionsKt.T(arrayList, "", null, null, null, 62);
            Intrinsics.d(codeVerifier, "codeVerifier");
            if ((uuid.length() == 0 ? false : !(StringsKt.D1(uuid, ' ', 0, 6) >= 0)) && AbstractC2205j0.x(codeVerifier)) {
                HashSet hashSet = collection != null ? new HashSet(collection) : new HashSet();
                hashSet.add(Scopes.OPEN_ID);
                Set unmodifiableSet = Collections.unmodifiableSet(hashSet);
                Intrinsics.c(unmodifiableSet, "unmodifiableSet(permissions)");
                this.f28677b = unmodifiableSet;
                this.f28678c = uuid;
                this.f28679d = codeVerifier;
                return;
            }
            throw new IllegalArgumentException("Failed requirement.");
        } catch (IllegalArgumentException e10) {
            throw new NoSuchElementException(e10.getMessage());
        }
    }

    public i(List list) {
        this.f28676a = 14;
        this.f28677b = list;
        this.f28678c = new k3.F[list.size()];
        this.f28679d = new C0210c(new Ch.d(23, this));
    }

    public i(Oc.b bVar, View view) {
        Object dVar;
        this.f28676a = 10;
        int i10 = Build.VERSION.SDK_INT;
        if (i10 >= 34) {
            dVar = new Oc.f();
        } else {
            dVar = i10 >= 33 ? new Oc.d() : null;
        }
        this.f28677b = dVar;
        this.f28678c = bVar;
        this.f28679d = view;
    }

    public i(C0.b bVar) {
        this.f28676a = 2;
        this.f28679d = bVar;
        this.f28677b = new s0(13, this);
    }

    public i(Context context, TypedArray typedArray) {
        this.f28676a = 21;
        this.f28677b = context;
        this.f28678c = typedArray;
    }

    public i(Q1.f fVar, Z6.a aVar, V2.f fVar2) {
        this.f28676a = 19;
        this.f28679d = fVar;
        this.f28677b = aVar;
        this.f28678c = fVar2;
    }

    public i(LayoutNode layoutNode) {
        this.f28676a = 15;
        this.f28677b = layoutNode;
        this.f28678c = new ArrayList();
        this.f28679d = layoutNode;
    }

    public i(ParcelFileDescriptor parcelFileDescriptor, ArrayList arrayList, F6.f fVar) {
        this.f28676a = 9;
        Y6.g.c(fVar, "Argument must not be null");
        this.f28677b = fVar;
        Y6.g.c(arrayList, "Argument must not be null");
        this.f28678c = arrayList;
        this.f28679d = new com.bumptech.glide.load.data.h(parcelFileDescriptor);
    }

    public i() {
        this.f28676a = 7;
        long[] jArr = S.f57898a;
        this.f28677b = new C5252J();
    }

    public i(ArrayDeque arrayDeque, BufferedReader bufferedReader) {
        this.f28676a = 13;
        this.f28678c = arrayDeque;
        this.f28677b = bufferedReader;
    }
}
