package C1;

import P4.y;
import R1.W;
import Rj.o;
import Uj.V;
import am.EnumC1212a;
import android.os.Parcelable;
import android.view.View;
import com.google.android.gms.auth.api.signin.GoogleSignInAccount;
import com.google.android.gms.common.api.Scope;
import ge.k;
import io.sentry.android.replay.m;
import io.sentry.rrweb.RRWebEvent;
import java.lang.reflect.Method;
import java.util.Comparator;
import java.util.Map;
import java.util.WeakHashMap;
import l4.C4138g;
import l4.C4140i;

/* loaded from: classes3.dex */
public final class g implements Comparator {

    /* renamed from: b, reason: collision with root package name */
    public static final /* synthetic */ g f2228b = new g(1);

    /* renamed from: c, reason: collision with root package name */
    public static final /* synthetic */ g f2229c = new g(21);

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f2230a;

    public /* synthetic */ g(int i10) {
        this.f2230a = i10;
    }

    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        switch (this.f2230a) {
            case 0:
                WeakHashMap weakHashMap = W.f13115a;
                float z5 = ((View) obj).getZ();
                float z6 = ((View) obj2).getZ();
                if (z5 > z6) {
                    return -1;
                }
                return z5 < z6 ? 1 : 0;
            case 1:
                Parcelable.Creator<GoogleSignInAccount> creator = GoogleSignInAccount.CREATOR;
                return ((Scope) obj).getScopeUri().compareTo(((Scope) obj2).getScopeUri());
            case 2:
                return ((Scope) obj).getScopeUri().compareTo(((Scope) obj2).getScopeUri());
            case 3:
                int parseInt = Integer.parseInt(((El.a) obj).f4311c);
                int parseInt2 = Integer.parseInt(((El.a) obj2).f4311c);
                if (parseInt > parseInt2) {
                    return 1;
                }
                return parseInt < parseInt2 ? -1 : 0;
            case 4:
                return ((Comparable) obj).compareTo((Comparable) obj2);
            case 5:
                return ((View) obj).getTop() - ((View) obj2).getTop();
            case 6:
                return y.D(((Method) obj).getName(), ((Method) obj2).getName());
            case 7:
                return y.D(((V) ((o) obj)).getName(), ((V) ((o) obj2)).getName());
            case 8:
                return y.D(((Wl.f) obj).f18113a, ((Wl.f) obj2).f18113a);
            case 9:
                return y.D(Integer.valueOf(((EnumC1212a) obj).f20124a), Integer.valueOf(((EnumC1212a) obj2).f20124a));
            case 10:
                return y.D(Integer.valueOf(((EnumC1212a) obj2).f20124a), Integer.valueOf(((EnumC1212a) obj).f20124a));
            case 11:
                long j10 = ((fe.d) obj).f44684c;
                long j11 = ((fe.d) obj2).f44684c;
                char[] cArr = k.f45331a;
                if (j10 < j11) {
                    return -1;
                }
                return j10 == j11 ? 0 : 1;
            case 12:
                return y.D(Long.valueOf(((m) obj).f48852b), Long.valueOf(((m) obj2).f48852b));
            case 13:
                return y.D(Long.valueOf(((RRWebEvent) obj).getTimestamp()), Long.valueOf(((RRWebEvent) obj2).getTimestamp()));
            case 14:
                return y.D(Long.valueOf(((RRWebEvent) obj).getTimestamp()), Long.valueOf(((RRWebEvent) obj2).getTimestamp()));
            case 15:
                return ((jf.e) obj).f50064d - ((jf.e) obj2).f50064d;
            case 16:
                return y.D((Integer) ((Map.Entry) obj).getKey(), (Integer) ((Map.Entry) obj2).getKey());
            case 17:
                return y.D((Integer) ((Map.Entry) obj).getKey(), (Integer) ((Map.Entry) obj2).getKey());
            case 18:
                return y.D(((C4138g) obj).f51261a, ((C4138g) obj2).f51261a);
            case 19:
                return y.D(((C4140i) obj).f51273a, ((C4140i) obj2).f51273a);
            case 20:
                return ((le.c) obj).compareTo((le.c) obj2);
            case 21:
                return Long.compare(((Long) obj).longValue(), ((Long) obj2).longValue());
            case 22:
                return zm.a.l(((um.h) obj).o1().f56502i - ((um.h) obj2).o1().f56502i);
            case 23:
                return zm.a.l(((um.h) obj).o1().f56502i - ((um.h) obj2).o1().f56502i);
            default:
                return ((x1.h) obj).f57353b - ((x1.h) obj2).f57353b;
        }
    }
}
