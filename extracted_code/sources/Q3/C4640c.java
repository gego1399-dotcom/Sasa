package q3;

import com.huawei.hms.flutter.map.constants.Param;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import ji.y;

/* renamed from: q3.c, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C4640c extends y {

    /* renamed from: c, reason: collision with root package name */
    public long f54288c;

    /* renamed from: d, reason: collision with root package name */
    public long[] f54289d;

    /* renamed from: e, reason: collision with root package name */
    public long[] f54290e;

    public static Serializable D(int i10, C2.y yVar) {
        if (i10 == 0) {
            return Double.valueOf(Double.longBitsToDouble(yVar.t()));
        }
        if (i10 == 1) {
            return Boolean.valueOf(yVar.z() == 1);
        }
        if (i10 == 2) {
            return F(yVar);
        }
        if (i10 != 3) {
            if (i10 == 8) {
                return E(yVar);
            }
            if (i10 != 10) {
                if (i10 != 11) {
                    return null;
                }
                Date date = new Date((long) Double.longBitsToDouble(yVar.t()));
                yVar.N(2);
                return date;
            }
            int D10 = yVar.D();
            ArrayList arrayList = new ArrayList(D10);
            for (int i11 = 0; i11 < D10; i11++) {
                Serializable D11 = D(yVar.z(), yVar);
                if (D11 != null) {
                    arrayList.add(D11);
                }
            }
            return arrayList;
        }
        HashMap hashMap = new HashMap();
        while (true) {
            String F5 = F(yVar);
            int z5 = yVar.z();
            if (z5 == 9) {
                return hashMap;
            }
            Serializable D12 = D(z5, yVar);
            if (D12 != null) {
                hashMap.put(F5, D12);
            }
        }
    }

    public static HashMap E(C2.y yVar) {
        int D10 = yVar.D();
        HashMap hashMap = new HashMap(D10);
        for (int i10 = 0; i10 < D10; i10++) {
            String F5 = F(yVar);
            Serializable D11 = D(yVar.z(), yVar);
            if (D11 != null) {
                hashMap.put(F5, D11);
            }
        }
        return hashMap;
    }

    public static String F(C2.y yVar) {
        int G5 = yVar.G();
        int i10 = yVar.f2400b;
        yVar.N(G5);
        return new String(yVar.f2399a, i10, G5);
    }

    public final boolean C(long j10, C2.y yVar) {
        if (yVar.z() != 2 || !"onMetaData".equals(F(yVar)) || yVar.a() == 0 || yVar.z() != 8) {
            return false;
        }
        HashMap E10 = E(yVar);
        Object obj = E10.get(Param.DURATION);
        if (obj instanceof Double) {
            double doubleValue = ((Double) obj).doubleValue();
            if (doubleValue > 0.0d) {
                this.f54288c = (long) (doubleValue * 1000000.0d);
            }
        }
        Object obj2 = E10.get("keyframes");
        if (obj2 instanceof Map) {
            Map map = (Map) obj2;
            Object obj3 = map.get("filepositions");
            Object obj4 = map.get("times");
            if ((obj3 instanceof List) && (obj4 instanceof List)) {
                List list = (List) obj3;
                List list2 = (List) obj4;
                int size = list2.size();
                this.f54289d = new long[size];
                this.f54290e = new long[size];
                for (int i10 = 0; i10 < size; i10++) {
                    Object obj5 = list.get(i10);
                    Object obj6 = list2.get(i10);
                    if (!(obj6 instanceof Double) || !(obj5 instanceof Double)) {
                        this.f54289d = new long[0];
                        this.f54290e = new long[0];
                        break;
                    }
                    this.f54289d[i10] = (long) (((Double) obj6).doubleValue() * 1000000.0d);
                    this.f54290e[i10] = ((Double) obj5).longValue();
                }
            }
        }
        return false;
    }
}
