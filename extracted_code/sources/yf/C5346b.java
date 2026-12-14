package yf;

/* renamed from: yf.b, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C5346b {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f58526a;

    public /* synthetic */ C5346b(int i10) {
        this.f58526a = i10;
    }

    public final String a(uf.d dVar) {
        String str;
        String str2;
        switch (this.f58526a) {
            case 0:
                if (dVar.b().equals(uf.b.f55495c)) {
                    str = "/agcgw_all/CN";
                } else if (dVar.b().equals(uf.b.f55497e)) {
                    str = "/agcgw_all/RU";
                } else if (dVar.b().equals(uf.b.f55496d)) {
                    str = "/agcgw_all/DE";
                } else {
                    if (!dVar.b().equals(uf.b.f55498f)) {
                        return null;
                    }
                    str = "/agcgw_all/SG";
                }
                return dVar.getString(str);
            default:
                if (dVar.b().equals(uf.b.f55495c)) {
                    str2 = "/agcgw_all/CN_back";
                } else if (dVar.b().equals(uf.b.f55497e)) {
                    str2 = "/agcgw_all/RU_back";
                } else if (dVar.b().equals(uf.b.f55496d)) {
                    str2 = "/agcgw_all/DE_back";
                } else {
                    if (!dVar.b().equals(uf.b.f55498f)) {
                        return null;
                    }
                    str2 = "/agcgw_all/SG_back";
                }
                return dVar.getString(str2);
        }
    }
}
