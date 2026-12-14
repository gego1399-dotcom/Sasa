package F2;

import java.util.Map;
import y3.C5295e;
import y3.C5302l;

/* loaded from: classes3.dex */
public final /* synthetic */ class p implements gd.h {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f4869a;

    @Override // gd.h
    public final boolean apply(Object obj) {
        switch (this.f4869a) {
            case 0:
                return ((Map.Entry) obj).getKey() != null;
            case 1:
                return ((String) obj) != null;
            case 2:
                return ((C5295e) obj).f58213c.equals("iTunSMPB");
            default:
                C5302l c5302l = (C5302l) obj;
                return c5302l.f58226b.equals("com.apple.iTunes") && c5302l.f58227c.equals("iTunSMPB");
        }
    }
}
