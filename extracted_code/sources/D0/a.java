package D0;

import A.s0;
import A0.C0076u;
import B.AbstractC0130d;
import B.AbstractC0173z;
import B.C0128c;
import B.G0;
import B.P0;
import C2.C0208a;
import C2.P;
import Fi.N;
import G2.p;
import G2.q;
import G2.r;
import G2.u;
import L.t;
import M0.C0586e;
import M0.v;
import M0.w;
import P4.y;
import S0.C0887w;
import S0.F;
import android.util.SparseArray;
import androidx.compose.ui.node.LayoutNode;
import androidx.compose.ui.platform.AndroidComposeView;
import androidx.room.I;
import com.google.android.recaptcha.internal.C2501o1;
import com.google.android.recaptcha.internal.L6;
import com.huawei.hms.maps.model.BitmapDescriptorFactory;
import com.shakebugs.shake.internal.V;
import d0.AbstractC2825j;
import d0.C2820e;
import dl.G;
import dl.J;
import dl.M;
import h0.E0;
import h0.H0;
import java.io.BufferedInputStream;
import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.security.InvalidAlgorithmParameterException;
import java.security.InvalidKeyException;
import java.util.ArrayList;
import java.util.HashMap;
import javax.crypto.Cipher;
import javax.crypto.CipherInputStream;
import javax.crypto.spec.IvParameterSpec;
import javax.crypto.spec.SecretKeySpec;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import y.C5276t;
import z0.C5364b;
import z0.C5367e;

/* loaded from: classes3.dex */
public final class a implements p {

    /* renamed from: a, reason: collision with root package name */
    public boolean f3050a;

    /* renamed from: b, reason: collision with root package name */
    public Object f3051b;

    /* renamed from: c, reason: collision with root package name */
    public Object f3052c;

    /* renamed from: d, reason: collision with root package name */
    public Object f3053d;

    /* renamed from: e, reason: collision with root package name */
    public Object f3054e;

    public a(L6 l62, String str, M m, C2501o1 c2501o1) {
        this.f3054e = l62;
        this.f3051b = str;
        this.f3052c = m;
        this.f3053d = c2501o1;
        this.f3050a = true;
    }

    public static int l(G2.n nVar, int i10) {
        int hashCode = nVar.f5519b.hashCode() + (nVar.f5518a * 31);
        if (i10 < 2) {
            long a2 = q.a(nVar.f5522e);
            return (hashCode * 31) + ((int) (a2 ^ (a2 >>> 32)));
        }
        return nVar.f5522e.hashCode() + (hashCode * 31);
    }

    public static G2.n n(int i10, DataInputStream dataInputStream) {
        r i11;
        int readInt = dataInputStream.readInt();
        String readUTF = dataInputStream.readUTF();
        if (i10 < 2) {
            long readLong = dataInputStream.readLong();
            G2.h hVar = new G2.h();
            hVar.a(Long.valueOf(readLong), "exo_len");
            i11 = r.f5528c.b(hVar);
        } else {
            i11 = A8.a.i(dataInputStream);
        }
        return new G2.n(readInt, readUTF, i11);
    }

    @Override // G2.p
    public boolean a() {
        Y.i iVar = (Y.i) this.f3053d;
        return ((File) iVar.f18534a).exists() || ((File) iVar.f18535b).exists();
    }

    @Override // G2.p
    public void b(HashMap hashMap) {
        if (this.f3050a) {
            e(hashMap);
        }
    }

    @Override // G2.p
    public void c(long j10) {
    }

    @Override // G2.p
    public void d(G2.n nVar) {
        this.f3050a = true;
    }

    @Override // G2.p
    public void delete() {
        Y.i iVar = (Y.i) this.f3053d;
        ((File) iVar.f18534a).delete();
        ((File) iVar.f18535b).delete();
    }

    @Override // G2.p
    public void e(HashMap hashMap) {
        DataOutputStream dataOutputStream;
        Y.i iVar = (Y.i) this.f3053d;
        DataOutputStream dataOutputStream2 = null;
        try {
            C0208a U02 = iVar.U0();
            u uVar = (u) this.f3054e;
            if (uVar == null) {
                this.f3054e = new u(U02);
            } else {
                uVar.a(U02);
            }
            dataOutputStream = new DataOutputStream((u) this.f3054e);
        } catch (Throwable th2) {
            th = th2;
        }
        try {
            dataOutputStream.writeInt(2);
            dataOutputStream.writeInt(0);
            dataOutputStream.writeInt(hashMap.size());
            int i10 = 0;
            for (G2.n nVar : hashMap.values()) {
                dataOutputStream.writeInt(nVar.f5518a);
                dataOutputStream.writeUTF(nVar.f5519b);
                A8.a.k(nVar.f5522e, dataOutputStream);
                i10 += l(nVar, 2);
            }
            dataOutputStream.writeInt(i10);
            dataOutputStream.close();
            ((File) iVar.f18535b).delete();
            String str = P.f2293a;
            this.f3050a = false;
        } catch (Throwable th3) {
            th = th3;
            dataOutputStream2 = dataOutputStream;
            P.h(dataOutputStream2);
            throw th;
        }
    }

    @Override // G2.p
    public void f(G2.n nVar, boolean z5) {
        this.f3050a = true;
    }

    @Override // G2.p
    public void g(HashMap hashMap, SparseArray sparseArray) {
        BufferedInputStream bufferedInputStream;
        DataInputStream dataInputStream;
        y.x(!this.f3050a);
        Cipher cipher = (Cipher) this.f3051b;
        Y.i iVar = (Y.i) this.f3053d;
        File file = (File) iVar.f18534a;
        File file2 = (File) iVar.f18534a;
        File file3 = (File) iVar.f18535b;
        if (file.exists() || file3.exists()) {
            DataInputStream dataInputStream2 = null;
            try {
                if (file3.exists()) {
                    file2.delete();
                    file3.renameTo(file2);
                }
                bufferedInputStream = new BufferedInputStream(new FileInputStream(file2));
                dataInputStream = new DataInputStream(bufferedInputStream);
            } catch (IOException unused) {
            } catch (Throwable th2) {
                th = th2;
            }
            try {
                int readInt = dataInputStream.readInt();
                if (readInt >= 0 && readInt <= 2) {
                    if ((dataInputStream.readInt() & 1) != 0) {
                        if (cipher != null) {
                            byte[] bArr = new byte[16];
                            dataInputStream.readFully(bArr);
                            IvParameterSpec ivParameterSpec = new IvParameterSpec(bArr);
                            try {
                                SecretKeySpec secretKeySpec = (SecretKeySpec) this.f3052c;
                                String str = P.f2293a;
                                cipher.init(2, secretKeySpec, ivParameterSpec);
                                dataInputStream = new DataInputStream(new CipherInputStream(bufferedInputStream, cipher));
                            } catch (InvalidAlgorithmParameterException e10) {
                                e = e10;
                                throw new IllegalStateException(e);
                            } catch (InvalidKeyException e11) {
                                e = e11;
                                throw new IllegalStateException(e);
                            }
                        }
                    }
                    int readInt2 = dataInputStream.readInt();
                    int i10 = 0;
                    for (int i11 = 0; i11 < readInt2; i11++) {
                        G2.n n = n(readInt, dataInputStream);
                        String str2 = n.f5519b;
                        hashMap.put(str2, n);
                        sparseArray.put(n.f5518a, str2);
                        i10 += l(n, readInt);
                    }
                    int readInt3 = dataInputStream.readInt();
                    boolean z5 = dataInputStream.read() == -1;
                    if (readInt3 == i10 && z5) {
                        P.h(dataInputStream);
                        return;
                    }
                }
                P.h(dataInputStream);
            } catch (IOException unused2) {
                dataInputStream2 = dataInputStream;
                if (dataInputStream2 != null) {
                    P.h(dataInputStream2);
                }
                hashMap.clear();
                sparseArray.clear();
                file2.delete();
                file3.delete();
            } catch (Throwable th3) {
                th = th3;
                dataInputStream2 = dataInputStream;
                if (dataInputStream2 != null) {
                    P.h(dataInputStream2);
                }
                throw th;
            }
            hashMap.clear();
            sparseArray.clear();
            file2.delete();
            file3.delete();
        }
    }

    public void h(S0.M m, float f6, long j10) {
        C0.b bVar = m.f14674a;
        float floatValue = ((Number) ((C0128c) this.f3052c).d()).floatValue();
        if (floatValue > BitmapDescriptorFactory.HUE_RED) {
            long b7 = C0076u.b(floatValue, j10);
            if (!this.f3050a) {
                C0.d.S(m, b7, f6, 0L, null, 124);
                return;
            }
            float d7 = C5367e.d(bVar.d());
            float b8 = C5367e.b(bVar.d());
            com.google.android.gms.auth.api.signin.internal.i iVar = bVar.f2201b;
            long G5 = iVar.G();
            iVar.v().k();
            try {
                ((com.google.android.gms.auth.api.signin.internal.i) ((s0) iVar.f28677b).f200b).v().g(BitmapDescriptorFactory.HUE_RED, BitmapDescriptorFactory.HUE_RED, d7, b8, 1);
                C0.d.S(m, b7, f6, 0L, null, 124);
            } finally {
                iVar.v().i();
                iVar.O(G5);
            }
        }
    }

    public int i() {
        return ((E0) this.f3051b).e();
    }

    public int j() {
        return ((E0) this.f3052c).e();
    }

    public void k(G.i iVar, G g8) {
        ArrayList arrayList = (ArrayList) this.f3053d;
        if (iVar instanceof G.g) {
            arrayList.add(iVar);
        } else if (iVar instanceof G.h) {
            arrayList.remove(((G.h) iVar).f5280a);
        } else if (iVar instanceof G.d) {
            arrayList.add(iVar);
        } else if (iVar instanceof G.e) {
            arrayList.remove(((G.e) iVar).f5276a);
        } else if (iVar instanceof G.b) {
            arrayList.add(iVar);
        } else if (iVar instanceof G.c) {
            arrayList.remove(((G.c) iVar).f5275a);
        } else if (!(iVar instanceof G.a)) {
            return;
        } else {
            arrayList.remove(((G.a) iVar).f5274a);
        }
        G.i iVar2 = (G.i) CollectionsKt.W(arrayList);
        if (Intrinsics.areEqual((G.i) this.f3054e, iVar2)) {
            return;
        }
        Continuation continuation = null;
        if (iVar2 != null) {
            C2820e c2820e = (C2820e) ((Function0) this.f3051b).invoke();
            boolean z5 = iVar2 instanceof G.g;
            float f6 = z5 ? c2820e.f41557c : iVar2 instanceof G.d ? c2820e.f41556b : iVar2 instanceof G.b ? c2820e.f41555a : BitmapDescriptorFactory.HUE_RED;
            P0 p02 = AbstractC2825j.f41572a;
            if (!z5) {
                if (iVar2 instanceof G.d) {
                    p02 = new P0(45, AbstractC0173z.f1322d, 2);
                } else if (iVar2 instanceof G.b) {
                    p02 = new P0(45, AbstractC0173z.f1322d, 2);
                }
            }
            J.x(g8, null, null, new G0(this, f6, p02, (Continuation) null), 3);
        } else {
            G.i iVar3 = (G.i) this.f3054e;
            P0 p03 = AbstractC2825j.f41572a;
            if (!(iVar3 instanceof G.g) && !(iVar3 instanceof G.d) && (iVar3 instanceof G.b)) {
                p03 = new P0(150, AbstractC0173z.f1322d, 2);
            }
            J.x(g8, null, null, new V(this, p03, continuation, 3), 3);
        }
        this.f3054e = iVar2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public int m(io.sentry.internal.debugmeta.b bVar, AndroidComposeView androidComposeView, boolean z5) {
        Object[] objArr;
        int i10;
        int i11;
        C0586e c0586e = (C0586e) this.f3052c;
        C0887w c0887w = (C0887w) this.f3054e;
        if (this.f3050a) {
            return 0;
        }
        try {
            this.f3050a = true;
            R6.p x10 = ((N) this.f3053d).x(bVar, androidComposeView);
            C5276t c5276t = (C5276t) x10.f13781c;
            int g8 = c5276t.g();
            for (int i12 = 0; i12 < g8; i12++) {
                w wVar = (w) c5276t.h(i12);
                if (!wVar.f10029d && !wVar.f10033h) {
                }
                objArr = false;
                break;
            }
            objArr = true;
            int g9 = c5276t.g();
            for (int i13 = 0; i13 < g9; i13++) {
                w wVar2 = (w) c5276t.h(i13);
                if (objArr != false || v.a(wVar2)) {
                    LayoutNode layoutNode = (LayoutNode) this.f3051b;
                    long j10 = wVar2.f10028c;
                    C0887w c0887w2 = (C0887w) this.f3054e;
                    int i14 = wVar2.f10034i;
                    F f6 = LayoutNode.f20930Q;
                    layoutNode.B(j10, c0887w2, i14, true);
                    if (!c0887w.f14886a.d()) {
                        c0586e.a(wVar2.f10026a, c0887w, v.a(wVar2));
                        c0887w.clear();
                    }
                }
            }
            boolean b7 = c0586e.b(x10, z5);
            if (!x10.f13780b) {
                int g10 = c5276t.g();
                for (int i15 = 0; i15 < g10; i15++) {
                    w wVar3 = (w) c5276t.h(i15);
                    if (!C5364b.b(v.g(wVar3, true), 0L) && wVar3.b()) {
                        i10 = 1;
                        break;
                    }
                }
            }
            i10 = 0;
            int g11 = c5276t.g();
            int i16 = 0;
            while (true) {
                if (i16 >= g11) {
                    i11 = 0;
                    break;
                }
                if (((w) c5276t.h(i16)).b()) {
                    i11 = 1;
                    break;
                }
                i16++;
            }
            int i17 = (b7 ? 1 : 0) | (i10 << 1) | (i11 << 2);
            this.f3050a = false;
            return i17;
        } catch (Throwable th2) {
            this.f3050a = false;
            throw th2;
        }
    }

    public void o(int i10, int i11) {
        if (i10 < BitmapDescriptorFactory.HUE_RED) {
            H.b.a("Index should be non-negative (" + i10 + ')');
        }
        ((E0) this.f3051b).g(i10);
        t tVar = (t) this.f3054e;
        if (i10 != tVar.f9499b) {
            tVar.f9499b = i10;
            int i12 = (i10 / 30) * 30;
            ((H0) tVar.f9498a).setValue(I.U1(Math.max(i12 - 100, 0), i12 + 130));
        }
        ((E0) this.f3052c).g(i11);
    }

    public a(Function0 function0, boolean z5) {
        this.f3050a = z5;
        this.f3051b = function0;
        this.f3052c = AbstractC0130d.a(BitmapDescriptorFactory.HUE_RED);
        this.f3053d = new ArrayList();
    }
}
