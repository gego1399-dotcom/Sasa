package T0;

import android.database.ContentObserver;
import android.net.Uri;
import android.os.Handler;
import com.google.android.gms.internal.auth.C2087v;
import java.util.Iterator;
import kotlin.Unit;

/* loaded from: classes3.dex */
public final class n1 extends ContentObserver {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f15419a = 1;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f15420b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n1(C2087v c2087v) {
        super(null);
        this.f15420b = c2087v;
    }

    @Override // android.database.ContentObserver
    public void onChange(boolean z5) {
        switch (this.f15419a) {
            case 1:
                C2087v c2087v = (C2087v) this.f15420b;
                synchronized (c2087v.f29463d) {
                    c2087v.f29464e = null;
                    com.google.android.gms.internal.auth.B.f29341i.incrementAndGet();
                }
                synchronized (c2087v) {
                    try {
                        Iterator it = c2087v.f29465f.iterator();
                        if (it.hasNext()) {
                            if (it.next() != null) {
                                throw new ClassCastException();
                            }
                            throw null;
                        }
                    } catch (Throwable th2) {
                        throw th2;
                    }
                }
                return;
            default:
                super.onChange(z5);
                return;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n1(fl.i iVar, Handler handler) {
        super(handler);
        this.f15420b = iVar;
    }

    @Override // android.database.ContentObserver
    public void onChange(boolean z5, Uri uri) {
        switch (this.f15419a) {
            case 0:
                ((fl.i) this.f15420b).n(Unit.INSTANCE);
                break;
            default:
                super.onChange(z5, uri);
                break;
        }
    }
}
