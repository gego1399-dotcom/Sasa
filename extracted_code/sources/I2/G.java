package I2;

import com.incognia.internal.Q4n;
import com.incognia.internal.pl2;
import java.util.concurrent.Executor;

/* loaded from: classes.dex */
public final /* synthetic */ class G implements Executor {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f6948a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f6949b;

    public /* synthetic */ G(int i10, Object obj) {
        this.f6948a = i10;
        this.f6949b = obj;
    }

    @Override // java.util.concurrent.Executor
    public final void execute(Runnable runnable) {
        switch (this.f6948a) {
            case 0:
                ((C2.K) this.f6949b).c(runnable);
                break;
            default:
                Q4n.b((pl2) this.f6949b, runnable);
                break;
        }
    }
}
