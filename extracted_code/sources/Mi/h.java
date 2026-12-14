package Mi;

import R1.Y;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import kotlin.collections.CollectionsKt;

/* loaded from: classes4.dex */
public final class h implements Iterator, Lj.a {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f10332a;

    /* renamed from: b, reason: collision with root package name */
    public Iterator f10333b;

    /* renamed from: c, reason: collision with root package name */
    public final Collection f10334c;

    public h(i iVar) {
        this.f10332a = 0;
        this.f10334c = iVar;
        this.f10333b = iVar.f10335a.iterator();
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        switch (this.f10332a) {
        }
        return this.f10333b.hasNext();
    }

    @Override // java.util.Iterator
    public final Object next() {
        switch (this.f10332a) {
            case 0:
                return ((i) this.f10334c).f10336b.invoke(this.f10333b.next());
            default:
                Object next = this.f10333b.next();
                ArrayList arrayList = (ArrayList) this.f10334c;
                View view = (View) next;
                ViewGroup viewGroup = view instanceof ViewGroup ? (ViewGroup) view : null;
                Y y6 = viewGroup != null ? new Y(0, viewGroup) : null;
                if (y6 == null || !y6.hasNext()) {
                    while (!this.f10333b.hasNext() && !arrayList.isEmpty()) {
                        this.f10333b = (Iterator) CollectionsKt.V(arrayList);
                        CollectionsKt.m0(arrayList);
                    }
                } else {
                    arrayList.add(this.f10333b);
                    this.f10333b = y6;
                }
                return next;
        }
    }

    @Override // java.util.Iterator
    public final void remove() {
        switch (this.f10332a) {
            case 0:
                this.f10333b.remove();
                return;
            default:
                throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }
    }

    public h(Y y6) {
        this.f10332a = 1;
        this.f10334c = new ArrayList();
        this.f10333b = y6;
    }
}
