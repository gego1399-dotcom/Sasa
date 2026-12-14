package Q0;

import androidx.compose.ui.node.NodeCoordinator;
import java.util.ArrayList;
import java.util.List;
import q1.AbstractC4632d;

/* loaded from: classes3.dex */
public interface M {
    default int c(r rVar, List list, int i10) {
        ArrayList arrayList = new ArrayList(list.size());
        int size = list.size();
        for (int i11 = 0; i11 < size; i11++) {
            arrayList.add(new C0705k((L) list.get(i11), EnumC0712s.f12663a, EnumC0713t.f12677b, 0));
        }
        return f(new C0715v(rVar, ((NodeCoordinator) rVar).f20990p.f20971y), arrayList, AbstractC4632d.b(i10, 0, 13)).getHeight();
    }

    default int d(r rVar, List list, int i10) {
        ArrayList arrayList = new ArrayList(list.size());
        int size = list.size();
        for (int i11 = 0; i11 < size; i11++) {
            arrayList.add(new C0705k((L) list.get(i11), EnumC0712s.f12663a, EnumC0713t.f12676a, 0));
        }
        return f(new C0715v(rVar, ((NodeCoordinator) rVar).f20990p.f20971y), arrayList, AbstractC4632d.b(0, i10, 7)).getWidth();
    }

    default int e(r rVar, List list, int i10) {
        ArrayList arrayList = new ArrayList(list.size());
        int size = list.size();
        for (int i11 = 0; i11 < size; i11++) {
            arrayList.add(new C0705k((L) list.get(i11), EnumC0712s.f12664b, EnumC0713t.f12677b, 0));
        }
        return f(new C0715v(rVar, ((NodeCoordinator) rVar).f20990p.f20971y), arrayList, AbstractC4632d.b(i10, 0, 13)).getHeight();
    }

    N f(O o3, List list, long j10);

    default int j(r rVar, List list, int i10) {
        ArrayList arrayList = new ArrayList(list.size());
        int size = list.size();
        for (int i11 = 0; i11 < size; i11++) {
            arrayList.add(new C0705k((L) list.get(i11), EnumC0712s.f12664b, EnumC0713t.f12676a, 0));
        }
        return f(new C0715v(rVar, ((NodeCoordinator) rVar).f20990p.f20971y), arrayList, AbstractC4632d.b(0, i10, 7)).getWidth();
    }
}
