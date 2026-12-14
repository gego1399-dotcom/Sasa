package kotlin.io;

import al.v;
import java.io.File;
import java.util.ArrayDeque;
import kotlin.NoWhenBranchMatchedException;
import kotlin.collections.AbstractC4072b;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes4.dex */
public final class h extends AbstractC4072b {

    /* renamed from: c, reason: collision with root package name */
    public final ArrayDeque f50875c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ v f50876d;

    public h(v vVar) {
        this.f50876d = vVar;
        ArrayDeque arrayDeque = new ArrayDeque();
        this.f50875c = arrayDeque;
        File file = (File) vVar.f20100b;
        if (file.isDirectory()) {
            arrayDeque.push(b(file));
        } else if (file.isFile()) {
            arrayDeque.push(new f(file));
        } else {
            this.f50834a = 2;
        }
    }

    @Override // kotlin.collections.AbstractC4072b
    public final void a() {
        File file;
        File a2;
        while (true) {
            ArrayDeque arrayDeque = this.f50875c;
            i iVar = (i) arrayDeque.peek();
            if (iVar == null) {
                file = null;
                break;
            }
            a2 = iVar.a();
            if (a2 == null) {
                arrayDeque.pop();
            } else if (Intrinsics.areEqual(a2, iVar.f50877a) || !a2.isDirectory() || arrayDeque.size() >= Integer.MAX_VALUE) {
                break;
            } else {
                arrayDeque.push(b(a2));
            }
        }
        file = a2;
        if (file == null) {
            this.f50834a = 2;
        } else {
            this.f50835b = file;
            this.f50834a = 1;
        }
    }

    public final d b(File file) {
        int ordinal = ((j) this.f50876d.f20101c).ordinal();
        if (ordinal == 0) {
            return new g(file);
        }
        if (ordinal == 1) {
            return new e(file);
        }
        throw new NoWhenBranchMatchedException();
    }
}
