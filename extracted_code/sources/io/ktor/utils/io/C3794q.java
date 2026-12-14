package io.ktor.utils.io;

import java.io.IOException;
import kotlin.jvm.internal.Intrinsics;
import pl.C4601a;
import pl.InterfaceC4609i;
import ql.C4673a;

/* renamed from: io.ktor.utils.io.q, reason: case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C3794q {

    /* renamed from: a, reason: collision with root package name */
    public final InterfaceC3796t f47704a;

    /* renamed from: b, reason: collision with root package name */
    public final C4673a f47705b;

    /* renamed from: c, reason: collision with root package name */
    public final G f47706c;

    /* renamed from: d, reason: collision with root package name */
    public final long f47707d;

    /* renamed from: e, reason: collision with root package name */
    public final InterfaceC4609i f47708e;

    /* renamed from: f, reason: collision with root package name */
    public final int[] f47709f;

    /* renamed from: g, reason: collision with root package name */
    public final C4601a f47710g;

    /* renamed from: h, reason: collision with root package name */
    public long f47711h;

    /* renamed from: i, reason: collision with root package name */
    public int f47712i;

    public C3794q(InterfaceC3796t channel, C4673a matchString, G writeChannel, long j10) {
        Intrinsics.d(channel, "channel");
        Intrinsics.d(matchString, "matchString");
        Intrinsics.d(writeChannel, "writeChannel");
        this.f47704a = channel;
        this.f47705b = matchString;
        this.f47706c = writeChannel;
        this.f47707d = j10;
        byte[] bArr = matchString.f54414a;
        if (bArr.length <= 0) {
            throw new IllegalArgumentException("Empty match string not permitted for scanning");
        }
        this.f47708e = channel.d();
        int[] iArr = new int[bArr.length];
        int length = bArr.length;
        int i10 = 0;
        for (int i11 = 1; i11 < length; i11++) {
            while (i10 > 0 && matchString.a(i11) != matchString.a(i10)) {
                i10 = iArr[i10 - 1];
            }
            if (matchString.a(i11) == matchString.a(i10)) {
                i10++;
            }
            iArr[i11] = i10;
        }
        this.f47709f = iArr;
        this.f47710g = new C4601a();
    }

    /* JADX WARN: Code restructure failed: missing block: B:22:0x005b, code lost:
    
        if (r1 == r3) goto L98;
     */
    /* JADX WARN: Code restructure failed: missing block: B:43:0x01b3, code lost:
    
        if (io.ktor.utils.io.J.g(r6, r2) == r3) goto L98;
     */
    /* JADX WARN: Code restructure failed: missing block: B:45:0x01de, code lost:
    
        if (io.ktor.utils.io.J.g(r6, r2) == r3) goto L98;
     */
    /* JADX WARN: Removed duplicated region for block: B:107:0x004a  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x0053  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x0084  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x0175 A[LOOP:0: B:29:0x0079->B:38:0x0175, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:39:0x018d A[EDGE_INSN: B:39:0x018d->B:40:0x018d BREAK  A[LOOP:0: B:29:0x0079->B:38:0x0175], SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:42:0x0193  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x01bd  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x00c3  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x011d  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x002b  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:42:0x01b3 -> B:18:0x01b6). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object a(Cj.c r26) {
        /*
            Method dump skipped, instructions count: 484
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: io.ktor.utils.io.C3794q.a(Cj.c):java.lang.Object");
    }

    public final void b(long j10) {
        long j11 = this.f47711h + j10;
        long j12 = this.f47707d;
        if (j11 <= j12) {
            return;
        }
        StringBuilder n = j0.f.n("Limit of ", j12, " bytes exceeded while searching for \"");
        C4673a c4673a = this.f47705b;
        Intrinsics.d(c4673a, "<this>");
        n.append(kotlin.text.p.k1(kotlin.text.p.b1(c4673a.f54414a), "\n", "\\n"));
        n.append('\"');
        throw new IOException(n.toString());
    }

    /* JADX WARN: Code restructure failed: missing block: B:39:0x00c2, code lost:
    
        if (r15 != r1) goto L47;
     */
    /* JADX WARN: Code restructure failed: missing block: B:40:0x00c4, code lost:
    
        return r1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:50:0x004c, code lost:
    
        if (r15 == r1) goto L46;
     */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0068  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x00c0  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x00d9  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x00dc  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x0044  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x003b  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0026  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:46:0x0042 -> B:21:0x005c). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:48:0x004c -> B:17:0x0050). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object c(Cj.c r15) {
        /*
            Method dump skipped, instructions count: 226
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: io.ktor.utils.io.C3794q.c(Cj.c):java.lang.Object");
    }

    /* JADX WARN: Code restructure failed: missing block: B:24:0x0067, code lost:
    
        if (r11 == r1) goto L42;
     */
    /* JADX WARN: Code restructure failed: missing block: B:29:0x008f, code lost:
    
        if (r2.h(r0) == r1) goto L42;
     */
    /* JADX WARN: Code restructure failed: missing block: B:32:0x00dd, code lost:
    
        return r1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:34:0x00d0, code lost:
    
        if (a(r0) == r1) goto L42;
     */
    /* JADX WARN: Code restructure failed: missing block: B:36:0x00db, code lost:
    
        if (r11 == r1) goto L42;
     */
    /* JADX WARN: Removed duplicated region for block: B:23:0x005d  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x004e  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0026  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:36:0x00db -> B:19:0x00de). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object d(boolean r10, Cj.c r11) {
        /*
            Method dump skipped, instructions count: 238
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: io.ktor.utils.io.C3794q.d(boolean, Cj.c):java.lang.Object");
    }
}
