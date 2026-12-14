package androidx.recyclerview.widget;

import java.util.List;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

/* loaded from: classes3.dex */
public abstract class V extends AbstractC1361e0 {
    final C1364g mDiffer;
    private final InterfaceC1360e mListener;

    public V(AbstractC1356c abstractC1356c) {
        U u = new U(this);
        this.mListener = u;
        C1354b c1354b = new C1354b(this);
        synchronized (AbstractC1356c.f22217a) {
            try {
                if (AbstractC1356c.f22218b == null) {
                    AbstractC1356c.f22218b = Executors.newFixedThreadPool(2);
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        ExecutorService executorService = AbstractC1356c.f22218b;
        M0 m02 = new M0();
        m02.f22039a = executorService;
        m02.f22040b = abstractC1356c;
        C1364g c1364g = new C1364g(c1354b, m02);
        this.mDiffer = c1364g;
        c1364g.f22229d.add(u);
    }

    public List<Object> getCurrentList() {
        return this.mDiffer.f22231f;
    }

    public Object getItem(int i10) {
        return this.mDiffer.f22231f.get(i10);
    }

    @Override // androidx.recyclerview.widget.AbstractC1361e0
    public int getItemCount() {
        return this.mDiffer.f22231f.size();
    }

    public void onCurrentListChanged(List<Object> list, List<Object> list2) {
    }

    public void submitList(List<Object> list) {
        this.mDiffer.b(list, null);
    }

    public void submitList(List<Object> list, Runnable runnable) {
        this.mDiffer.b(list, runnable);
    }
}
