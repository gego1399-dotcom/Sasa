package Km;

import A.B;
import A.D;
import B.C0149m0;
import B.C0167w;
import C2.P;
import Em.V;
import Gl.I;
import Gl.L;
import P4.y;
import Rd.C0790a0;
import Rd.U;
import Rd.Y;
import Rd.w0;
import T0.C0937x0;
import V7.C0996a;
import V7.J;
import a5.C1126b;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.media.AudioFocusRequest;
import android.text.Layout;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.util.Base64;
import android.util.Pair;
import androidx.recyclerview.widget.LinearLayoutManager;
import bk.InterfaceC1530b;
import com.checkout.components.card.CardComponent;
import com.checkout.components.core.data.remote.CardCvvTokenizeApi;
import com.checkout.components.core.network.model.response.ErrorResponse;
import com.checkout.components.interfaces.component.PaymentButtonAction;
import com.checkout.components.interfaces.component.StoredCardSubmitHandler;
import com.checkout.components.interfaces.error.CheckoutError;
import com.checkout.components.interfaces.error.CheckoutErrorCode;
import com.google.android.gms.internal.measurement.C2282q7;
import com.google.android.gms.internal.measurement.T5;
import com.huawei.hms.maps.model.BitmapDescriptorFactory;
import d1.AbstractC2837h;
import d1.C2834e;
import d1.C2835f;
import d1.C2836g;
import d1.M;
import d1.q;
import d1.r;
import d1.s;
import dc.C2914i0;
import e0.C3090a0;
import e0.J1;
import e1.AbstractC3165n;
import e1.C3161j;
import gl.InterfaceC3432T;
import gl.l0;
import h1.InterfaceC3529h;
import io.sentry.android.core.C;
import java.text.Bidi;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.TreeMap;
import java.util.TreeSet;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import mk.C4327a;
import mk.InterfaceC4331e;
import o2.C4479d;
import org.chromium.net.impl.JavaUploadDataSinkBase;
import q1.InterfaceC4633e;
import qj.AbstractC4667a;
import xb.C5194a;
import xb.C5195b;
import zk.C5431b;
import zk.C5435f;

/* loaded from: classes4.dex */
public final class f implements H3.e, StoredCardSubmitHandler, r, sk.l {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f9359a;

    /* renamed from: b, reason: collision with root package name */
    public Object f9360b;

    /* renamed from: c, reason: collision with root package name */
    public Object f9361c;

    /* renamed from: d, reason: collision with root package name */
    public Object f9362d;

    /* renamed from: e, reason: collision with root package name */
    public Object f9363e;

    /* renamed from: f, reason: collision with root package name */
    public Object f9364f;

    public /* synthetic */ f(int i10) {
        this.f9359a = i10;
    }

    public static final G8.l k(f fVar, Exception exc) {
        String message = exc.getMessage();
        if (message == null) {
            message = "CVV tokenization failed due to an internal error";
        }
        String X10 = kotlin.jvm.internal.k.X(exc);
        CheckoutError.Internal internal = new CheckoutError.Internal("CVV tokenize request failed - ".concat(message), CheckoutErrorCode.TOKENIZE_REQUEST_FAILED, com.checkout.components.interfaces.error.a.b((K8.b) fVar.f9363e));
        K8.c.b((K8.c) fVar.f9362d, internal, X10, 4);
        return new G8.l(internal);
    }

    public static final G8.l l(f fVar, V v10) {
        String f6 = j0.f.f(v10.f4411a.f5855d, "nullResponseBody: httpStatus=");
        CheckoutError.Internal internal = new CheckoutError.Internal("CVV tokenize request failed - ".concat("Success response is null, can not be parsed"), CheckoutErrorCode.TOKENIZE_REQUEST_FAILED, com.checkout.components.interfaces.error.a.b((K8.b) fVar.f9363e));
        K8.c.b((K8.c) fVar.f9362d, internal, f6, 4);
        return new G8.l(internal);
    }

    public static final G8.l m(f fVar, V v10) {
        Object m66constructorimpl;
        Object m66constructorimpl2;
        ErrorResponse errorResponse;
        String str;
        Object obj;
        I i10 = v10.f4411a;
        try {
            Result.Companion companion = Result.INSTANCE;
            L l10 = v10.f4413c;
            m66constructorimpl = Result.m66constructorimpl(l10 != null ? l10.d() : null);
        } catch (Throwable th2) {
            Result.Companion companion2 = Result.INSTANCE;
            m66constructorimpl = Result.m66constructorimpl(ResultKt.createFailure(th2));
        }
        if (Result.m72isFailureimpl(m66constructorimpl)) {
            m66constructorimpl = null;
        }
        String message = (String) m66constructorimpl;
        if (message == null || StringsKt.G1(message)) {
            message = null;
        }
        if (message == null) {
            errorResponse = null;
        } else {
            try {
                m66constructorimpl2 = Result.m66constructorimpl((ErrorResponse) ((Ig.r) fVar.f9364f).fromJson(message));
            } catch (Throwable th3) {
                Result.Companion companion3 = Result.INSTANCE;
                m66constructorimpl2 = Result.m66constructorimpl(ResultKt.createFailure(th3));
            }
            if (Result.m72isFailureimpl(m66constructorimpl2)) {
                m66constructorimpl2 = null;
            }
            errorResponse = (ErrorResponse) m66constructorimpl2;
        }
        CheckoutErrorCode checkoutErrorCode = CheckoutErrorCode.TOKENIZE_REQUEST_FAILED;
        if (message == null) {
            message = j0.f.f(i10.f5855d, "HTTP ");
        }
        Intrinsics.d(message, "message");
        CheckoutError.Request request = new CheckoutError.Request("CVV tokenize request failed - ".concat(message), checkoutErrorCode, com.checkout.components.interfaces.error.a.f((K8.b) fVar.f9363e, errorResponse != null ? errorResponse.errorCodes : null, errorResponse != null ? errorResponse.requestId : null, Integer.valueOf(i10.f5855d), 1));
        K8.c cVar = (K8.c) fVar.f9362d;
        int i11 = i10.f5855d;
        Object obj2 = "null";
        if (errorResponse == null || (str = errorResponse.errorType) == null) {
            str = "null";
        }
        if (errorResponse != null && (obj = errorResponse.errorCodes) != null) {
            obj2 = obj;
        }
        K8.c.b(cVar, request, "serverError: httpStatus=" + i11 + " errorType=" + str + " errorCodes=" + obj2, 4);
        return new G8.l(request);
    }

    public float A(int i10, boolean z5, boolean z6) {
        int i11;
        int i12;
        int i13 = i10;
        Layout layout = (Layout) this.f9360b;
        if (!z6) {
            return x(i10, z5);
        }
        int d7 = AbstractC3165n.d(layout, i13, z6);
        int lineStart = layout.getLineStart(d7);
        int lineEnd = layout.getLineEnd(d7);
        if (i13 != lineStart && i13 != lineEnd) {
            return x(i10, z5);
        }
        if (i13 == 0 || i13 == layout.getText().length()) {
            return x(i10, z5);
        }
        int B10 = B(i13, z6);
        boolean z10 = layout.getParagraphDirection(layout.getLineForOffset(C(B10))) == -1;
        int J10 = J(lineEnd, lineStart);
        int C9 = C(B10);
        int i14 = lineStart - C9;
        int i15 = J10 - C9;
        Bidi r5 = r(B10);
        Bidi createLineBidi = r5 != null ? r5.createLineBidi(i14, i15) : null;
        if (createLineBidi == null || createLineBidi.getRunCount() == 1) {
            boolean isRtlCharAt = layout.isRtlCharAt(lineStart);
            if (z5 || z10 == isRtlCharAt) {
                z10 = !z10;
            }
            return i13 == lineStart ? z10 : !z10 ? layout.getLineLeft(d7) : layout.getLineRight(d7);
        }
        int runCount = createLineBidi.getRunCount();
        C3161j[] c3161jArr = new C3161j[runCount];
        for (int i16 = 0; i16 < runCount; i16++) {
            c3161jArr[i16] = new C3161j(createLineBidi.getRunStart(i16) + lineStart, createLineBidi.getRunLimit(i16) + lineStart, createLineBidi.getRunLevel(i16) % 2 == 1);
        }
        int runCount2 = createLineBidi.getRunCount();
        byte[] bArr = new byte[runCount2];
        for (int i17 = 0; i17 < runCount2; i17++) {
            bArr[i17] = (byte) createLineBidi.getRunLevel(i17);
        }
        Bidi.reorderVisually(bArr, 0, c3161jArr, 0, runCount);
        if (i13 == lineStart) {
            int i18 = 0;
            while (true) {
                if (i18 >= runCount) {
                    i12 = -1;
                    break;
                }
                if (c3161jArr[i18].f43873a == i13) {
                    i12 = i18;
                    break;
                }
                i18++;
            }
            boolean z11 = (z5 || z10 == c3161jArr[i12].f43875c) ? !z10 : z10;
            return (i12 == 0 && z11) ? layout.getLineLeft(d7) : (i12 != runCount - 1 || z11) ? z11 ? layout.getPrimaryHorizontal(c3161jArr[i12 - 1].f43873a) : layout.getPrimaryHorizontal(c3161jArr[i12 + 1].f43873a) : layout.getLineRight(d7);
        }
        if (i13 > J10) {
            i13 = J(i13, lineStart);
        }
        int i19 = 0;
        while (true) {
            if (i19 >= runCount) {
                i11 = -1;
                break;
            }
            if (c3161jArr[i19].f43874b == i13) {
                i11 = i19;
                break;
            }
            i19++;
        }
        boolean z12 = (z5 || z10 == c3161jArr[i11].f43875c) ? z10 : !z10;
        return (i11 == 0 && z12) ? layout.getLineLeft(d7) : (i11 != runCount - 1 || z12) ? z12 ? layout.getPrimaryHorizontal(c3161jArr[i11 - 1].f43874b) : layout.getPrimaryHorizontal(c3161jArr[i11 + 1].f43874b) : layout.getLineRight(d7);
    }

    public int B(int i10, boolean z5) {
        ArrayList arrayList = (ArrayList) this.f9361c;
        int B10 = CollectionsKt.B(arrayList, Integer.valueOf(i10));
        int i11 = B10 < 0 ? -(B10 + 1) : B10 + 1;
        if (z5 && i11 > 0) {
            int i12 = i11 - 1;
            if (i10 == ((Number) arrayList.get(i12)).intValue()) {
                return i12;
            }
        }
        return i11;
    }

    public int C(int i10) {
        if (i10 == 0) {
            return 0;
        }
        return ((Number) ((ArrayList) this.f9361c).get(i10 - 1)).intValue();
    }

    public Boolean D() {
        return (Boolean) this.f9361c;
    }

    public Boolean E() {
        return (Boolean) this.f9360b;
    }

    public String F() {
        return (String) this.f9364f;
    }

    public J1 G() {
        switch (this.f9359a) {
        }
        return (J1) this.f9360b;
    }

    public void H(int i10) {
        if (i10 == -2) {
            ((B9.e) this.f9362d).invoke(Boolean.TRUE);
        } else if (i10 == -1) {
            ((B9.e) this.f9362d).invoke(Boolean.FALSE);
        } else {
            if (i10 != 1) {
                return;
            }
            ((B.I) this.f9361c).invoke();
        }
    }

    public void I() {
        AudioFocusRequest audioFocusRequest = (AudioFocusRequest) this.f9364f;
        if (audioFocusRequest == null || audioFocusRequest == null) {
            return;
        }
        ((m) this.f9360b).f9385a.a().abandonAudioFocusRequest(audioFocusRequest);
    }

    public int J(int i10, int i11) {
        while (i10 > i11) {
            char charAt = ((Layout) this.f9360b).getText().charAt(i10 - 1);
            if (charAt != ' ' && charAt != '\n' && charAt != 5760 && ((Intrinsics.e(charAt, JavaUploadDataSinkBase.DEFAULT_UPLOAD_BUFFER_SIZE) < 0 || Intrinsics.e(charAt, 8202) > 0 || charAt == 8199) && charAt != 8287 && charAt != 12288)) {
                return i10;
            }
            i10--;
        }
        return i10;
    }

    public void K(String key, Object obj) {
        Intrinsics.d(key, "key");
        ((LinkedHashMap) this.f9360b).put(key, obj);
        InterfaceC3432T interfaceC3432T = (InterfaceC3432T) ((LinkedHashMap) this.f9362d).get(key);
        if (interfaceC3432T != null) {
            ((l0) interfaceC3432T).i(obj);
        }
        InterfaceC3432T interfaceC3432T2 = (InterfaceC3432T) ((LinkedHashMap) this.f9363e).get(key);
        if (interfaceC3432T2 != null) {
            ((l0) interfaceC3432T2).i(obj);
        }
    }

    public void L(String str, String str2) {
        ((HashMap) this.f9360b).put(str, str2);
    }

    public void M(w0 w0Var) {
        this.f9362d = w0Var;
    }

    public void N(List list) {
        if (list == null) {
            throw new NullPointerException("Null binaries");
        }
        this.f9364f = list;
    }

    public void O(Y y6) {
        this.f9361c = y6;
    }

    public void P(C0790a0 c0790a0) {
        this.f9363e = c0790a0;
    }

    public void Q(List list) {
        this.f9360b = list;
    }

    public void R() {
        this.f9364f = ((Jm.a) this.f9363e).f8630e == 0 ? null : new AudioFocusRequest.Builder(((Jm.a) this.f9363e).f8630e).setAudioAttributes(((Jm.a) this.f9363e).a()).setOnAudioFocusChangeListener(new A2.e(1, this)).build();
    }

    @Override // d1.r
    public boolean a() {
        ArrayList arrayList = (ArrayList) this.f9364f;
        int size = arrayList.size();
        for (int i10 = 0; i10 < size; i10++) {
            if (((q) arrayList.get(i10)).f41706a.a()) {
                return true;
            }
        }
        return false;
    }

    @Override // sk.l
    public void b() {
        ((B9.q) this.f9361c).b();
        B9.q qVar = (B9.q) this.f9362d;
        ((HashMap) qVar.f1753b).put((C5435f) this.f9363e, new Ek.a((InterfaceC1530b) CollectionsKt.r0((ArrayList) this.f9364f)));
    }

    @Override // H3.e
    public int c(long j10) {
        long[] jArr = (long[]) this.f9361c;
        int b7 = P.b(jArr, j10, false);
        if (b7 < jArr.length) {
            return b7;
        }
        return -1;
    }

    @Override // sk.l
    public void d(C5435f c5435f, C5431b c5431b, C5435f c5435f2) {
        ((B9.q) this.f9360b).d(c5435f, c5431b, c5435f2);
    }

    @Override // sk.l
    public sk.l e(C5431b c5431b, C5435f c5435f) {
        return ((B9.q) this.f9360b).e(c5431b, c5435f);
    }

    @Override // H3.e
    public List f(long j10) {
        N3.c cVar = (N3.c) this.f9360b;
        Map map = (Map) this.f9362d;
        HashMap hashMap = (HashMap) this.f9363e;
        HashMap hashMap2 = (HashMap) this.f9364f;
        ArrayList arrayList = new ArrayList();
        cVar.g(j10, cVar.f10514h, arrayList);
        TreeMap treeMap = new TreeMap();
        cVar.i(j10, false, cVar.f10514h, treeMap);
        cVar.h(j10, map, hashMap, cVar.f10514h, treeMap);
        ArrayList arrayList2 = new ArrayList();
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            Pair pair = (Pair) it.next();
            String str = (String) hashMap2.get(pair.second);
            if (str != null) {
                byte[] decode = Base64.decode(str, 0);
                Bitmap decodeByteArray = BitmapFactory.decodeByteArray(decode, 0, decode.length);
                N3.f fVar = (N3.f) hashMap.get(pair.first);
                fVar.getClass();
                arrayList2.add(new B2.b(null, null, null, decodeByteArray, fVar.f10533c, 0, fVar.f10535e, fVar.f10532b, 0, LinearLayoutManager.INVALID_OFFSET, -3.4028235E38f, fVar.f10536f, fVar.f10537g, false, -16777216, fVar.f10540j, BitmapDescriptorFactory.HUE_RED, 0));
            }
        }
        for (Map.Entry entry : treeMap.entrySet()) {
            N3.f fVar2 = (N3.f) hashMap.get(entry.getKey());
            fVar2.getClass();
            B2.a aVar = (B2.a) entry.getValue();
            CharSequence charSequence = aVar.f1409a;
            charSequence.getClass();
            SpannableStringBuilder spannableStringBuilder = (SpannableStringBuilder) charSequence;
            for (N3.a aVar2 : (N3.a[]) spannableStringBuilder.getSpans(0, spannableStringBuilder.length(), N3.a.class)) {
                spannableStringBuilder.replace(spannableStringBuilder.getSpanStart(aVar2), spannableStringBuilder.getSpanEnd(aVar2), (CharSequence) "");
            }
            for (int i10 = 0; i10 < spannableStringBuilder.length(); i10++) {
                if (spannableStringBuilder.charAt(i10) == ' ') {
                    int i11 = i10 + 1;
                    int i12 = i11;
                    while (i12 < spannableStringBuilder.length() && spannableStringBuilder.charAt(i12) == ' ') {
                        i12++;
                    }
                    int i13 = i12 - i11;
                    if (i13 > 0) {
                        spannableStringBuilder.delete(i10, i13 + i10);
                    }
                }
            }
            if (spannableStringBuilder.length() > 0 && spannableStringBuilder.charAt(0) == ' ') {
                spannableStringBuilder.delete(0, 1);
            }
            for (int i14 = 0; i14 < spannableStringBuilder.length() - 1; i14++) {
                if (spannableStringBuilder.charAt(i14) == '\n') {
                    int i15 = i14 + 1;
                    if (spannableStringBuilder.charAt(i15) == ' ') {
                        spannableStringBuilder.delete(i15, i14 + 2);
                    }
                }
            }
            if (spannableStringBuilder.length() > 0 && spannableStringBuilder.charAt(spannableStringBuilder.length() - 1) == ' ') {
                spannableStringBuilder.delete(spannableStringBuilder.length() - 1, spannableStringBuilder.length());
            }
            for (int i16 = 0; i16 < spannableStringBuilder.length() - 1; i16++) {
                if (spannableStringBuilder.charAt(i16) == ' ') {
                    int i17 = i16 + 1;
                    if (spannableStringBuilder.charAt(i17) == '\n') {
                        spannableStringBuilder.delete(i16, i17);
                    }
                }
            }
            if (spannableStringBuilder.length() > 0 && spannableStringBuilder.charAt(spannableStringBuilder.length() - 1) == '\n') {
                spannableStringBuilder.delete(spannableStringBuilder.length() - 1, spannableStringBuilder.length());
            }
            float f6 = fVar2.f10533c;
            int i18 = fVar2.f10534d;
            aVar.f1413e = f6;
            aVar.f1414f = i18;
            aVar.f1415g = fVar2.f10535e;
            aVar.f1416h = fVar2.f10532b;
            aVar.f1420l = fVar2.f10536f;
            float f10 = fVar2.f10539i;
            int i19 = fVar2.f10538h;
            aVar.f1419k = f10;
            aVar.f1418j = i19;
            aVar.f1422p = fVar2.f10540j;
            arrayList2.add(aVar.a());
        }
        return arrayList2;
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [java.lang.Object, kotlin.Lazy] */
    @Override // d1.r
    public float g() {
        return ((Number) this.f9363e.getValue()).floatValue();
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [java.lang.Object, kotlin.Lazy] */
    @Override // d1.r
    public float h() {
        return ((Number) this.f9362d.getValue()).floatValue();
    }

    @Override // H3.e
    public long i(int i10) {
        return ((long[]) this.f9361c)[i10];
    }

    /* JADX WARN: Code restructure failed: missing block: B:31:0x00c8, code lost:
    
        if (r8.invoke(r6) == r7) goto L43;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:14:0x00f9  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x00fe  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0101  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x00ba  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x00ce  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x0066  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0036  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object j(com.checkout.components.card.CardComponent r22, boolean r23, kotlin.jvm.functions.Function1 r24, kotlin.jvm.functions.Function1 r25, kotlin.coroutines.Continuation r26) {
        /*
            Method dump skipped, instructions count: 277
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: Km.f.j(com.checkout.components.card.CardComponent, boolean, kotlin.jvm.functions.Function1, kotlin.jvm.functions.Function1, kotlin.coroutines.Continuation):java.lang.Object");
    }

    @Override // H3.e
    public int n() {
        return ((long[]) this.f9361c).length;
    }

    public void o(d5.g gVar, Class cls) {
        ((ArrayList) this.f9363e).add(new kotlin.Pair(gVar, cls));
    }

    public void p(g5.a aVar, Class cls) {
        ((ArrayList) this.f9361c).add(new kotlin.Pair(aVar, cls));
    }

    public void q(C5194a c5194a, String str) {
        HashMap hashMap = (HashMap) this.f9362d;
        if (str == null) {
            str = "";
        }
        if (!hashMap.containsKey(str)) {
            hashMap.put(str, new ArrayList());
        }
        ((List) hashMap.get(str)).add(c5194a);
    }

    /* JADX WARN: Code restructure failed: missing block: B:20:0x0074, code lost:
    
        if (r6.getRunCount() == 1) goto L25;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.text.Bidi r(int r15) {
        /*
            r14 = this;
            java.lang.Object r0 = r14.f9360b
            android.text.Layout r0 = (android.text.Layout) r0
            java.lang.Object r1 = r14.f9361c
            java.util.ArrayList r1 = (java.util.ArrayList) r1
            java.lang.Object r2 = r14.f9362d
            java.util.ArrayList r2 = (java.util.ArrayList) r2
            java.lang.Object r3 = r14.f9363e
            boolean[] r3 = (boolean[]) r3
            boolean r4 = r3[r15]
            if (r4 == 0) goto L1b
            java.lang.Object r15 = r2.get(r15)
            java.text.Bidi r15 = (java.text.Bidi) r15
            return r15
        L1b:
            r4 = 0
            if (r15 != 0) goto L20
            r5 = r4
            goto L2c
        L20:
            int r5 = r15 + (-1)
            java.lang.Object r5 = r1.get(r5)
            java.lang.Number r5 = (java.lang.Number) r5
            int r5 = r5.intValue()
        L2c:
            java.lang.Object r1 = r1.get(r15)
            java.lang.Number r1 = (java.lang.Number) r1
            int r1 = r1.intValue()
            int r11 = r1 - r5
            java.lang.Object r6 = r14.f9364f
            char[] r6 = (char[]) r6
            if (r6 == 0) goto L44
            int r7 = r6.length
            if (r7 >= r11) goto L42
            goto L44
        L42:
            r7 = r6
            goto L47
        L44:
            char[] r6 = new char[r11]
            goto L42
        L47:
            java.lang.CharSequence r6 = r0.getText()
            android.text.TextUtils.getChars(r6, r5, r1, r7, r4)
            boolean r1 = java.text.Bidi.requiresBidi(r7, r4, r11)
            r5 = 0
            r13 = 1
            if (r1 == 0) goto L76
            int r1 = r14.C(r15)
            int r1 = r0.getLineForOffset(r1)
            int r0 = r0.getParagraphDirection(r1)
            r1 = -1
            if (r0 != r1) goto L67
            r12 = r13
            goto L68
        L67:
            r12 = r4
        L68:
            java.text.Bidi r6 = new java.text.Bidi
            r9 = 0
            r10 = 0
            r8 = 0
            r6.<init>(r7, r8, r9, r10, r11, r12)
            int r0 = r6.getRunCount()
            if (r0 != r13) goto L77
        L76:
            r6 = r5
        L77:
            r2.set(r15, r6)
            r3[r15] = r13
            if (r6 == 0) goto L87
            java.lang.Object r15 = r14.f9364f
            char[] r15 = (char[]) r15
            if (r7 != r15) goto L86
            r7 = r5
            goto L87
        L86:
            r7 = r15
        L87:
            r14.f9364f = r7
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: Km.f.r(int):java.text.Bidi");
    }

    public U s() {
        List list;
        C0790a0 c0790a0 = (C0790a0) this.f9363e;
        if (c0790a0 != null && (list = (List) this.f9364f) != null) {
            return new U((List) this.f9360b, (Y) this.f9361c, (w0) this.f9362d, c0790a0, list);
        }
        StringBuilder sb2 = new StringBuilder();
        if (((C0790a0) this.f9363e) == null) {
            sb2.append(" signal");
        }
        if (((List) this.f9364f) == null) {
            sb2.append(" binaries");
        }
        throw new IllegalStateException(B.p(sb2, "Missing required properties:"));
    }

    /* JADX WARN: Code restructure failed: missing block: B:20:0x006b, code lost:
    
        if (r2.tokenize(r0) == r1) goto L26;
     */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x006d, code lost:
    
        return r1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x0056, code lost:
    
        if (r6 == r1) goto L26;
     */
    /* JADX WARN: Removed duplicated region for block: B:19:0x0062  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x003a  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0024  */
    @Override // com.checkout.components.interfaces.component.StoredCardSubmitHandler
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object showNewCardFormErrors(kotlin.coroutines.Continuation r6) {
        /*
            r5 = this;
            boolean r0 = r6 instanceof V7.I
            if (r0 == 0) goto L13
            r0 = r6
            V7.I r0 = (V7.I) r0
            int r1 = r0.m
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.m = r1
            goto L18
        L13:
            V7.I r0 = new V7.I
            r0.<init>(r5, r6)
        L18:
            java.lang.Object r6 = r0.f16803k
            java.lang.Object r1 = Bj.h.getCOROUTINE_SUSPENDED()
            int r2 = r0.m
            r3 = 2
            r4 = 1
            if (r2 == 0) goto L3a
            if (r2 == r4) goto L34
            if (r2 != r3) goto L2c
            kotlin.ResultKt.a(r6)
            goto L6e
        L2c:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r0)
            throw r6
        L34:
            com.checkout.components.card.CardComponent r2 = r0.f16802j
            kotlin.ResultKt.a(r6)
            goto L59
        L3a:
            kotlin.ResultKt.a(r6)
            java.lang.Object r6 = r5.f9363e
            kotlin.jvm.functions.Function0 r6 = (kotlin.jvm.functions.Function0) r6
            java.lang.Object r6 = r6.invoke()
            r2 = r6
            com.checkout.components.card.CardComponent r2 = (com.checkout.components.card.CardComponent) r2
            boolean r6 = r2.isTokenizationInProgress()
            if (r6 != 0) goto L71
            r0.f16802j = r2
            r0.m = r4
            java.lang.Object r6 = r2.isReadyForTokenization(r0)
            if (r6 != r1) goto L59
            goto L6d
        L59:
            java.lang.Boolean r6 = (java.lang.Boolean) r6
            boolean r6 = r6.booleanValue()
            if (r6 == 0) goto L62
            goto L71
        L62:
            r6 = 0
            r0.f16802j = r6
            r0.m = r3
            java.lang.Object r6 = r2.tokenize(r0)
            if (r6 != r1) goto L6e
        L6d:
            return r1
        L6e:
            kotlin.Unit r6 = kotlin.Unit.INSTANCE
            return r6
        L71:
            kotlin.Unit r6 = kotlin.Unit.INSTANCE
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: Km.f.showNewCardFormErrors(kotlin.coroutines.Continuation):java.lang.Object");
    }

    @Override // com.checkout.components.interfaces.component.StoredCardSubmitHandler
    public Object submitNewCard(String str, Continuation continuation) {
        CardComponent cardComponent = (CardComponent) ((Function0) this.f9363e).invoke();
        Continuation continuation2 = null;
        Object j10 = j(cardComponent, true, new C0996a(cardComponent, continuation2, 1), new J((PaymentButtonAction) this.f9364f, str, cardComponent, continuation2, 0), continuation);
        return j10 == Bj.h.getCOROUTINE_SUSPENDED() ? j10 : Unit.INSTANCE;
    }

    /* JADX WARN: Code restructure failed: missing block: B:36:0x011c, code lost:
    
        if (r2 == r12) goto L51;
     */
    /* JADX WARN: Removed duplicated region for block: B:15:0x0156  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x0166  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0169  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x015b  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x00f6  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x00fc  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x00f9  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x00dc  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x0132  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x0160  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x0077  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0036  */
    @Override // com.checkout.components.interfaces.component.StoredCardSubmitHandler
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object submitPayment(java.lang.String r26, java.lang.String r27, com.checkout.components.interfaces.api.TokenizableComponent r28, java.lang.String r29, kotlin.coroutines.Continuation r30) {
        /*
            Method dump skipped, instructions count: 390
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: Km.f.submitPayment(java.lang.String, java.lang.String, com.checkout.components.interfaces.api.TokenizableComponent, java.lang.String, kotlin.coroutines.Continuation):java.lang.Object");
    }

    @Override // sk.l
    public void t(C5435f c5435f, Ek.f fVar) {
        ((B9.q) this.f9360b).t(c5435f, fVar);
    }

    @Override // com.checkout.components.interfaces.component.StoredCardSubmitHandler
    public Object tokenizeNewCard(Continuation continuation) {
        CardComponent cardComponent = (CardComponent) ((Function0) this.f9363e).invoke();
        Continuation continuation2 = null;
        Object j10 = j(cardComponent, false, new C0996a(cardComponent, continuation2, 2), new C0996a(cardComponent, continuation2, 0), continuation);
        return j10 == Bj.h.getCOROUTINE_SUSPENDED() ? j10 : Unit.INSTANCE;
    }

    public HashMap u() {
        HashMap hashMap = new HashMap((HashMap) this.f9360b);
        Ih.g gVar = (Ih.g) this.f9361c;
        if (gVar != null) {
            hashMap.putAll(new HashMap(gVar.f8121b));
        }
        Iterator it = ((ArrayList) this.f9363e).iterator();
        int i10 = 1;
        while (it.hasNext()) {
            C5195b c5195b = (C5195b) it.next();
            String e10 = AbstractC4667a.e(i10, "&promo");
            c5195b.getClass();
            HashMap hashMap2 = new HashMap();
            for (Map.Entry entry : c5195b.f57506a.entrySet()) {
                String valueOf = String.valueOf(e10);
                String valueOf2 = String.valueOf((String) entry.getKey());
                hashMap2.put(valueOf2.length() != 0 ? valueOf.concat(valueOf2) : new String(valueOf), (String) entry.getValue());
            }
            hashMap.putAll(hashMap2);
            i10++;
        }
        Iterator it2 = ((ArrayList) this.f9364f).iterator();
        int i11 = 1;
        while (it2.hasNext()) {
            hashMap.putAll(((C5194a) it2.next()).b(AbstractC4667a.e(i11, "&pr")));
            i11++;
        }
        int i12 = 1;
        for (Map.Entry entry2 : ((HashMap) this.f9362d).entrySet()) {
            List<C5194a> list = (List) entry2.getValue();
            String e11 = AbstractC4667a.e(i12, "&il");
            int i13 = 1;
            for (C5194a c5194a : list) {
                String valueOf3 = String.valueOf(e11);
                String valueOf4 = String.valueOf(AbstractC4667a.e(i13, "pi"));
                hashMap.putAll(c5194a.b(valueOf4.length() != 0 ? valueOf3.concat(valueOf4) : new String(valueOf3)));
                i13++;
            }
            if (!TextUtils.isEmpty((CharSequence) entry2.getKey())) {
                hashMap.put(String.valueOf(e11).concat("nm"), (String) entry2.getKey());
            }
            i12++;
        }
        return hashMap;
    }

    @Override // sk.l
    public sk.m v(C5435f c5435f) {
        return ((B9.q) this.f9360b).v(c5435f);
    }

    public C4479d w(Context context) {
        Intrinsics.d(context, "context");
        Set set = (Set) this.f9362d;
        return set != null ? new C4479d(set) : new C4479d(xa.b.a(context));
    }

    public float x(int i10, boolean z5) {
        Layout layout = (Layout) this.f9360b;
        int lineEnd = layout.getLineEnd(layout.getLineForOffset(i10));
        if (i10 > lineEnd) {
            i10 = lineEnd;
        }
        return z5 ? layout.getPrimaryHorizontal(i10) : layout.getSecondaryHorizontal(i10);
    }

    @Override // sk.l
    public void y(C5435f c5435f, Object obj) {
        ((B9.q) this.f9360b).y(c5435f, obj);
    }

    public Map z() {
        return (Map) this.f9363e;
    }

    public /* synthetic */ f(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, int i10) {
        this.f9359a = i10;
        this.f9360b = obj;
        this.f9361c = obj2;
        this.f9362d = obj3;
        this.f9363e = obj4;
        this.f9364f = obj5;
    }

    public f() {
        this.f9359a = 18;
        this.f9360b = new HashMap();
        this.f9362d = new HashMap();
        this.f9363e = new ArrayList();
        this.f9364f = new ArrayList();
        L("&t", "screenview");
    }

    public f(CardCvvTokenizeApi api, String publicKey, K8.c logger, K8.b bVar, Ig.r errorResponseAdapter) {
        this.f9359a = 4;
        Intrinsics.d(api, "api");
        Intrinsics.d(publicKey, "publicKey");
        Intrinsics.d(logger, "logger");
        Intrinsics.d(errorResponseAdapter, "errorResponseAdapter");
        this.f9360b = api;
        this.f9361c = publicKey;
        this.f9362d = logger;
        this.f9363e = bVar;
        this.f9364f = errorResponseAdapter;
    }

    public f(md.U u, C2282q7 c2282q7, HashMap hashMap) {
        this.f9359a = 8;
        this.f9360b = new ConcurrentHashMap();
        u.getClass();
        this.f9361c = u;
        c2282q7.getClass();
        this.f9362d = c2282q7;
        this.f9364f = hashMap;
        y.k(!hashMap.isEmpty());
        this.f9363e = T5.f29978c;
    }

    public f(m mVar, B.I i10, B9.e eVar) {
        this.f9359a = 0;
        this.f9360b = mVar;
        this.f9361c = i10;
        this.f9362d = eVar;
        this.f9363e = mVar.f9387c;
        R();
    }

    public f(D d7) {
        this.f9359a = 3;
        this.f9360b = null;
        this.f9361c = null;
        this.f9362d = null;
        this.f9363e = null;
        this.f9364f = null;
    }

    public f(Map initialState) {
        this.f9359a = 16;
        Intrinsics.d(initialState, "initialState");
        this.f9360b = kotlin.collections.y.A(initialState);
        this.f9361c = new LinkedHashMap();
        this.f9362d = new LinkedHashMap();
        this.f9363e = new LinkedHashMap();
        this.f9364f = new C0937x0(1, this);
    }

    public f(Layout layout) {
        this.f9359a = 12;
        this.f9360b = layout;
        ArrayList arrayList = new ArrayList();
        int i10 = 0;
        do {
            int D12 = StringsKt.D1(((Layout) this.f9360b).getText(), '\n', i10, 4);
            i10 = D12 < 0 ? ((Layout) this.f9360b).getText().length() : D12 + 1;
            arrayList.add(Integer.valueOf(i10));
        } while (i10 < ((Layout) this.f9360b).getText().length());
        this.f9361c = arrayList;
        int size = arrayList.size();
        ArrayList arrayList2 = new ArrayList(size);
        for (int i11 = 0; i11 < size; i11++) {
            arrayList2.add(null);
        }
        this.f9362d = arrayList2;
        this.f9363e = new boolean[((ArrayList) this.f9361c).size()];
        ((ArrayList) this.f9361c).size();
    }

    public f(N3.c cVar, HashMap hashMap, HashMap hashMap2, HashMap hashMap3) {
        this.f9359a = 1;
        this.f9360b = cVar;
        this.f9363e = hashMap2;
        this.f9364f = hashMap3;
        this.f9362d = Collections.unmodifiableMap(hashMap);
        TreeSet treeSet = new TreeSet();
        int i10 = 0;
        cVar.d(treeSet, false);
        long[] jArr = new long[treeSet.size()];
        Iterator it = treeSet.iterator();
        while (it.hasNext()) {
            jArr[i10] = ((Long) it.next()).longValue();
            i10++;
        }
        this.f9361c = jArr;
    }

    public f(C2836g c2836g, M m, List list, InterfaceC4633e interfaceC4633e, InterfaceC3529h interfaceC3529h) {
        int i10;
        String str;
        ArrayList arrayList;
        String str2;
        List list2;
        C2836g c2836g2 = c2836g;
        M m6 = m;
        this.f9359a = 9;
        this.f9360b = c2836g2;
        this.f9361c = list;
        kotlin.j jVar = kotlin.j.f50884b;
        final int i11 = 0;
        this.f9362d = LazyKt.a(jVar, new Function0(this) { // from class: d1.o

            /* renamed from: b, reason: collision with root package name */
            public final /* synthetic */ Km.f f41698b;

            {
                this.f41698b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                Object obj;
                Object obj2;
                switch (i11) {
                    case 0:
                        ArrayList arrayList2 = (ArrayList) this.f41698b.f9364f;
                        if (arrayList2.isEmpty()) {
                            obj = null;
                        } else {
                            Object obj3 = arrayList2.get(0);
                            float h6 = ((q) obj3).f41706a.h();
                            int O6 = CollectionsKt.O(arrayList2);
                            int i12 = 1;
                            if (1 <= O6) {
                                while (true) {
                                    Object obj4 = arrayList2.get(i12);
                                    float h10 = ((q) obj4).f41706a.h();
                                    if (Float.compare(h6, h10) < 0) {
                                        obj3 = obj4;
                                        h6 = h10;
                                    }
                                    if (i12 != O6) {
                                        i12++;
                                    }
                                }
                            }
                            obj = obj3;
                        }
                        q qVar = (q) obj;
                        return Float.valueOf(qVar != null ? qVar.f41706a.h() : BitmapDescriptorFactory.HUE_RED);
                    default:
                        ArrayList arrayList3 = (ArrayList) this.f41698b.f9364f;
                        if (arrayList3.isEmpty()) {
                            obj2 = null;
                        } else {
                            Object obj5 = arrayList3.get(0);
                            float c2 = ((q) obj5).f41706a.f51196i.c();
                            int O10 = CollectionsKt.O(arrayList3);
                            int i13 = 1;
                            if (1 <= O10) {
                                while (true) {
                                    Object obj6 = arrayList3.get(i13);
                                    float c4 = ((q) obj6).f41706a.f51196i.c();
                                    if (Float.compare(c2, c4) < 0) {
                                        obj5 = obj6;
                                        c2 = c4;
                                    }
                                    if (i13 != O10) {
                                        i13++;
                                    }
                                }
                            }
                            obj2 = obj5;
                        }
                        q qVar2 = (q) obj2;
                        return Float.valueOf(qVar2 != null ? qVar2.f41706a.f51196i.c() : BitmapDescriptorFactory.HUE_RED);
                }
            }
        });
        final int i12 = 1;
        this.f9363e = LazyKt.a(jVar, new Function0(this) { // from class: d1.o

            /* renamed from: b, reason: collision with root package name */
            public final /* synthetic */ Km.f f41698b;

            {
                this.f41698b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                Object obj;
                Object obj2;
                switch (i12) {
                    case 0:
                        ArrayList arrayList2 = (ArrayList) this.f41698b.f9364f;
                        if (arrayList2.isEmpty()) {
                            obj = null;
                        } else {
                            Object obj3 = arrayList2.get(0);
                            float h6 = ((q) obj3).f41706a.h();
                            int O6 = CollectionsKt.O(arrayList2);
                            int i122 = 1;
                            if (1 <= O6) {
                                while (true) {
                                    Object obj4 = arrayList2.get(i122);
                                    float h10 = ((q) obj4).f41706a.h();
                                    if (Float.compare(h6, h10) < 0) {
                                        obj3 = obj4;
                                        h6 = h10;
                                    }
                                    if (i122 != O6) {
                                        i122++;
                                    }
                                }
                            }
                            obj = obj3;
                        }
                        q qVar = (q) obj;
                        return Float.valueOf(qVar != null ? qVar.f41706a.h() : BitmapDescriptorFactory.HUE_RED);
                    default:
                        ArrayList arrayList3 = (ArrayList) this.f41698b.f9364f;
                        if (arrayList3.isEmpty()) {
                            obj2 = null;
                        } else {
                            Object obj5 = arrayList3.get(0);
                            float c2 = ((q) obj5).f41706a.f51196i.c();
                            int O10 = CollectionsKt.O(arrayList3);
                            int i13 = 1;
                            if (1 <= O10) {
                                while (true) {
                                    Object obj6 = arrayList3.get(i13);
                                    float c4 = ((q) obj6).f41706a.f51196i.c();
                                    if (Float.compare(c2, c4) < 0) {
                                        obj5 = obj6;
                                        c2 = c4;
                                    }
                                    if (i13 != O10) {
                                        i13++;
                                    }
                                }
                            }
                            obj2 = obj5;
                        }
                        q qVar2 = (q) obj2;
                        return Float.valueOf(qVar2 != null ? qVar2.f41706a.f51196i.c() : BitmapDescriptorFactory.HUE_RED);
                }
            }
        });
        s sVar = m6.f41650b;
        C2836g c2836g3 = AbstractC2837h.f41676a;
        ArrayList arrayList2 = c2836g2.f41675d;
        String str3 = c2836g2.f41673b;
        List emptyList = (arrayList2 == null || (emptyList = CollectionsKt.w0(arrayList2, new C2835f(i12))) == null) ? CollectionsKt.emptyList() : emptyList;
        ArrayList arrayList3 = new ArrayList();
        kotlin.collections.m mVar = new kotlin.collections.m();
        int size = emptyList.size();
        int i13 = 0;
        int i14 = 0;
        while (true) {
            int i15 = 14;
            if (i13 < size) {
                C2834e c2834e = (C2834e) emptyList.get(i13);
                C2834e a2 = C2834e.a(c2834e, sVar.a((s) c2834e.f41667a), i11, 14);
                Object obj = a2.f41667a;
                int i16 = a2.f41669c;
                int i17 = a2.f41668b;
                while (i14 < i17 && !mVar.isEmpty()) {
                    C2834e c2834e2 = (C2834e) mVar.last();
                    int i18 = c2834e2.f41669c;
                    List list3 = emptyList;
                    Object obj2 = c2834e2.f41667a;
                    if (i17 < i18) {
                        arrayList3.add(new C2834e(i14, i17, obj2));
                        i14 = i17;
                        emptyList = list3;
                    } else {
                        int i19 = size;
                        arrayList3.add(new C2834e(i14, i18, obj2));
                        i14 = c2834e2.f41669c;
                        while (!mVar.isEmpty() && i14 == ((C2834e) mVar.last()).f41669c) {
                            mVar.removeLast();
                        }
                        emptyList = list3;
                        size = i19;
                    }
                }
                List list4 = emptyList;
                int i20 = size;
                if (i14 < i17) {
                    arrayList3.add(new C2834e(i14, i17, sVar));
                    i14 = i17;
                }
                C2834e c2834e3 = (C2834e) mVar.x();
                if (c2834e3 != null) {
                    int i21 = c2834e3.f41669c;
                    Object obj3 = c2834e3.f41667a;
                    int i22 = c2834e3.f41668b;
                    if (i22 == i17 && i21 == i16) {
                        mVar.removeLast();
                        mVar.addLast(new C2834e(i17, i16, ((s) obj3).a((s) obj)));
                    } else if (i22 == i21) {
                        arrayList3.add(new C2834e(i22, i21, obj3));
                        mVar.removeLast();
                        mVar.addLast(new C2834e(i17, i16, obj));
                    } else if (i21 >= i16) {
                        mVar.addLast(new C2834e(i17, i16, ((s) obj3).a((s) obj)));
                    } else {
                        throw new IllegalArgumentException();
                    }
                } else {
                    mVar.addLast(new C2834e(i17, i16, obj));
                }
                i13++;
                emptyList = list4;
                size = i20;
                i11 = 0;
            } else {
                while (i14 <= str3.length() && !mVar.isEmpty()) {
                    C2834e c2834e4 = (C2834e) mVar.last();
                    Object obj4 = c2834e4.f41667a;
                    int i23 = c2834e4.f41669c;
                    arrayList3.add(new C2834e(i14, i23, obj4));
                    while (!mVar.isEmpty() && i23 == ((C2834e) mVar.last()).f41669c) {
                        mVar.removeLast();
                    }
                    i14 = i23;
                }
                if (i14 < str3.length()) {
                    arrayList3.add(new C2834e(i14, str3.length(), sVar));
                }
                if (arrayList3.isEmpty()) {
                    i10 = 0;
                    arrayList3.add(new C2834e(0, 0, sVar));
                } else {
                    i10 = 0;
                }
                ArrayList arrayList4 = new ArrayList(arrayList3.size());
                int size2 = arrayList3.size();
                int i24 = i10;
                while (i24 < size2) {
                    C2834e c2834e5 = (C2834e) arrayList3.get(i24);
                    int i25 = c2834e5.f41668b;
                    int i26 = c2834e5.f41669c;
                    if (i25 != i26) {
                        str = str3.substring(i25, i26);
                        Intrinsics.c(str, "substring(...)");
                    } else {
                        str = "";
                    }
                    List a10 = AbstractC2837h.a(c2836g2, i25, i26, new ci.r(i15));
                    C2836g c2836g4 = new C2836g(str, a10 == null ? CollectionsKt.emptyList() : a10);
                    s sVar2 = (s) c2834e5.f41667a;
                    if (sVar2.f41710b == Integer.MIN_VALUE) {
                        arrayList = arrayList3;
                        str2 = str3;
                        sVar2 = new s(sVar2.f41709a, sVar.f41710b, sVar2.f41711c, sVar2.f41712d, sVar2.f41713e, sVar2.f41714f, sVar2.f41715g, sVar2.f41716h, sVar2.f41717i);
                    } else {
                        arrayList = arrayList3;
                        str2 = str3;
                    }
                    M m8 = new M(m6.f41649a, sVar.a(sVar2));
                    List list5 = c2836g4.f41672a;
                    List emptyList2 = list5 == null ? CollectionsKt.emptyList() : list5;
                    List list6 = (List) this.f9361c;
                    ArrayList arrayList5 = new ArrayList(list6.size());
                    int size3 = list6.size();
                    int i27 = 0;
                    while (i27 < size3) {
                        C2834e c2834e6 = (C2834e) list6.get(i27);
                        int i28 = c2834e6.f41668b;
                        s sVar3 = sVar;
                        int i29 = c2834e6.f41669c;
                        if (AbstractC2837h.b(i25, i26, i28, i29)) {
                            if (i25 > i28 || i29 > i26) {
                                j1.a.a("placeholder can not overlap with paragraph.");
                            }
                            list2 = list6;
                            arrayList5.add(new C2834e(i28 - i25, i29 - i25, c2834e6.f41667a));
                        } else {
                            list2 = list6;
                        }
                        i27++;
                        list6 = list2;
                        sVar = sVar3;
                    }
                    arrayList4.add(new q(new l1.d(str, m8, emptyList2, arrayList5, interfaceC3529h, interfaceC4633e), i25, i26));
                    i24++;
                    c2836g2 = c2836g;
                    m6 = m;
                    str3 = str2;
                    arrayList3 = arrayList;
                    i15 = 14;
                }
                this.f9364f = arrayList4;
                return;
            }
        }
    }

    public f(C4327a c4327a, InterfaceC4331e typeParameterResolver, Lazy lazy) {
        this.f9359a = 14;
        Intrinsics.d(typeParameterResolver, "typeParameterResolver");
        this.f9360b = c4327a;
        this.f9361c = typeParameterResolver;
        this.f9362d = lazy;
        this.f9363e = lazy;
        this.f9364f = new C2914i0(this, typeParameterResolver);
    }

    public f(C1126b c1126b) {
        this.f9359a = 6;
        this.f9360b = CollectionsKt.I0(c1126b.f19811a);
        this.f9361c = CollectionsKt.I0(c1126b.f19812b);
        this.f9362d = CollectionsKt.I0(c1126b.f19813c);
        this.f9363e = CollectionsKt.I0(c1126b.f19814d);
        this.f9364f = CollectionsKt.I0(c1126b.f19815e);
    }

    public f(B9.q qVar, B9.q qVar2, C5435f c5435f, ArrayList arrayList) {
        this.f9359a = 17;
        this.f9361c = qVar;
        this.f9362d = qVar2;
        this.f9363e = c5435f;
        this.f9364f = arrayList;
        this.f9360b = qVar;
    }

    public f(C c2) {
        this.f9359a = 13;
        this.f9360b = c2;
        this.f9361c = null;
        this.f9362d = null;
        this.f9363e = null;
        this.f9364f = null;
    }

    public f(C c2, byte[] bArr) {
        this.f9359a = 13;
        this.f9360b = c2;
        this.f9361c = bArr;
        this.f9362d = null;
        this.f9363e = null;
        this.f9364f = null;
    }

    public f(J1 j12, C0149m0 c0149m0, C0167w c0167w, Function0 function0, int i10) {
        this.f9359a = i10;
        switch (i10) {
            case 11:
                this.f9360b = j12;
                this.f9361c = c0149m0;
                this.f9362d = c0167w;
                this.f9363e = function0;
                this.f9364f = new C3090a0(this, 1);
                break;
            default:
                this.f9360b = j12;
                this.f9361c = c0149m0;
                this.f9362d = c0167w;
                this.f9363e = function0;
                this.f9364f = new C3090a0(this, 0);
                break;
        }
    }
}
