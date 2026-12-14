package org.mp4parser.boxes.iso23001.part7;

import Rh.C;
import java.math.BigInteger;
import java.util.Arrays;

/* loaded from: classes4.dex */
public class CencSampleAuxiliaryDataFormat {
    public byte[] iv = new byte[0];
    public Pair[] pairs = null;

    public interface Pair {
        int clear();

        long encrypted();
    }

    public Pair createPair(int i10, long j10) {
        if (i10 <= 127) {
            if (j10 <= 127) {
                b bVar = new b();
                bVar.f53671a = (byte) i10;
                bVar.f53672b = (byte) j10;
                return bVar;
            }
            if (j10 <= 32767) {
                e eVar = new e(0);
                eVar.f53680c = (byte) i10;
                eVar.f53679b = (short) j10;
                return eVar;
            }
            if (j10 <= 2147483647L) {
                c cVar = new c(0);
                cVar.f53675c = (byte) i10;
                cVar.f53674b = (int) j10;
                return cVar;
            }
            d dVar = new d();
            dVar.f53676a = (byte) i10;
            dVar.f53677b = j10;
            return dVar;
        }
        if (i10 <= 32767) {
            if (j10 <= 127) {
                e eVar2 = new e(1);
                eVar2.f53679b = (short) i10;
                eVar2.f53680c = (byte) j10;
                return eVar2;
            }
            if (j10 <= 32767) {
                j jVar = new j();
                jVar.f53690a = (short) i10;
                jVar.f53691b = (short) j10;
                return jVar;
            }
            if (j10 <= 2147483647L) {
                h hVar = new h(1);
                hVar.f53686b = (short) i10;
                hVar.f53687c = (int) j10;
                return hVar;
            }
            i iVar = new i();
            iVar.f53688a = (short) i10;
            iVar.f53689b = j10;
            return iVar;
        }
        if (j10 <= 127) {
            c cVar2 = new c(1);
            cVar2.f53674b = i10;
            cVar2.f53675c = (byte) j10;
            return cVar2;
        }
        if (j10 <= 32767) {
            h hVar2 = new h(0);
            hVar2.f53687c = i10;
            hVar2.f53686b = (short) j10;
            return hVar2;
        }
        if (j10 <= 2147483647L) {
            f fVar = new f();
            fVar.f53681a = i10;
            fVar.f53682b = (int) j10;
            return fVar;
        }
        g gVar = new g();
        gVar.f53683a = i10;
        gVar.f53684b = j10;
        return gVar;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        CencSampleAuxiliaryDataFormat cencSampleAuxiliaryDataFormat = (CencSampleAuxiliaryDataFormat) obj;
        if (!new BigInteger(this.iv).equals(new BigInteger(cencSampleAuxiliaryDataFormat.iv))) {
            return false;
        }
        Pair[] pairArr = this.pairs;
        Pair[] pairArr2 = cencSampleAuxiliaryDataFormat.pairs;
        return pairArr == null ? pairArr2 == null : Arrays.equals(pairArr, pairArr2);
    }

    public int getSize() {
        int length = this.iv.length;
        Pair[] pairArr = this.pairs;
        if (pairArr == null || pairArr.length <= 0) {
            return length;
        }
        return (pairArr.length * 6) + length + 2;
    }

    public int hashCode() {
        byte[] bArr = this.iv;
        int hashCode = (bArr != null ? Arrays.hashCode(bArr) : 0) * 31;
        Pair[] pairArr = this.pairs;
        return hashCode + (pairArr != null ? Arrays.hashCode(pairArr) : 0);
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder("Entry{iv=");
        sb2.append(zm.a.i(0, this.iv));
        sb2.append(", pairs=");
        return C.s(sb2, Arrays.toString(this.pairs), '}');
    }
}
