package nc;

import com.google.android.gms.common.internal.Preconditions;
import java.io.IOException;
import java.net.URL;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;

/* loaded from: classes3.dex */
public final class V implements Runnable {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f52455a = 1;

    /* renamed from: b, reason: collision with root package name */
    public final URL f52456b;

    /* renamed from: c, reason: collision with root package name */
    public final byte[] f52457c;

    /* renamed from: d, reason: collision with root package name */
    public final String f52458d;

    /* renamed from: e, reason: collision with root package name */
    public final Map f52459e;

    /* renamed from: f, reason: collision with root package name */
    public final Object f52460f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ ji.y f52461g;

    public V(W w6, String str, URL url, byte[] bArr, Map map, U u) {
        Objects.requireNonNull(w6);
        this.f52461g = w6;
        Preconditions.checkNotEmpty(str);
        Preconditions.checkNotNull(url);
        Preconditions.checkNotNull(u);
        this.f52456b = url;
        this.f52457c = bArr;
        this.f52460f = u;
        this.f52458d = str;
        this.f52459e = map;
    }

    public void a(int i10, IOException iOException, byte[] bArr, Map map) {
        C4384g0 c4384g0 = ((C4390i0) ((R0) this.f52461g).f50144b).f52674h;
        C4390i0.m(c4384g0);
        c4384g0.K(new androidx.fragment.app.B0(this, i10, iOException, bArr, map));
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Not initialized variable reg: 13, insn: 0x0285: MOVE (r11 I:??[OBJECT, ARRAY]) = (r13 I:??[OBJECT, ARRAY]), block:B:177:0x0283 */
    /* JADX WARN: Not initialized variable reg: 13, insn: 0x0288: MOVE (r12 I:??[OBJECT, ARRAY]) = (r13 I:??[OBJECT, ARRAY]), block:B:174:0x0287 */
    /* JADX WARN: Removed duplicated region for block: B:126:0x02f8  */
    /* JADX WARN: Removed duplicated region for block: B:129:0x02e3 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:139:0x02c3  */
    /* JADX WARN: Removed duplicated region for block: B:142:0x02ae A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:49:0x0176  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x0161 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:61:0x0154  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x013f A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r8v25, types: [java.io.OutputStream] */
    /* JADX WARN: Type inference failed for: r8v26, types: [java.io.OutputStream] */
    /* JADX WARN: Type inference failed for: r8v35, types: [java.io.OutputStream] */
    /* JADX WARN: Type inference failed for: r8v37 */
    /* JADX WARN: Type inference failed for: r8v38 */
    /* JADX WARN: Type inference failed for: r8v39 */
    /* JADX WARN: Type inference failed for: r8v40 */
    /* JADX WARN: Type inference failed for: r8v42, types: [boolean] */
    /* JADX WARN: Type inference failed for: r8v49 */
    /* JADX WARN: Type inference failed for: r8v50 */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void run() {
        /*
            Method dump skipped, instructions count: 792
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: nc.V.run():void");
    }

    public V(R0 r02, String str, URL url, byte[] bArr, HashMap hashMap, Q0 q02) {
        Objects.requireNonNull(r02);
        this.f52461g = r02;
        Preconditions.checkNotEmpty(str);
        Preconditions.checkNotNull(url);
        Preconditions.checkNotNull(q02);
        this.f52456b = url;
        this.f52457c = bArr;
        this.f52460f = q02;
        this.f52458d = str;
        this.f52459e = hashMap;
    }
}
