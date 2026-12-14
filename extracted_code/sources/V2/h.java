package V2;

import C2.P;
import I2.C0493k;
import Rh.C;
import android.os.Handler;
import android.os.Message;
import java.io.IOException;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CopyOnWriteArraySet;

/* loaded from: classes3.dex */
public final /* synthetic */ class h implements Handler.Callback {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f16458a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f16459b;

    public /* synthetic */ h(int i10, Object obj) {
        this.f16458a = i10;
        this.f16459b = obj;
    }

    @Override // android.os.Handler.Callback
    public final boolean handleMessage(Message message) {
        int i10 = this.f16458a;
        int i11 = 3;
        Object obj = this.f16459b;
        switch (i10) {
            case 0:
                i iVar = (i) obj;
                j jVar = iVar.f16461b;
                boolean z5 = iVar.f16470k;
                if (!z5) {
                    int i12 = message.what;
                    if (i12 == 1) {
                        try {
                            j.a(jVar);
                            return true;
                        } catch (C0493k e10) {
                            iVar.f16464e.obtainMessage(2, new IOException(e10)).sendToTarget();
                            return true;
                        }
                    }
                    if (i12 == 2) {
                        if (!z5) {
                            iVar.f16470k = true;
                            iVar.f16466g.sendEmptyMessage(4);
                        }
                        Object obj2 = message.obj;
                        String str = P.f2293a;
                        Handler handler = jVar.f16476f;
                        handler.getClass();
                        handler.post(new T2.p(i11, jVar, (IOException) obj2));
                        return true;
                    }
                }
                return false;
            default:
                n nVar = (n) obj;
                CopyOnWriteArraySet copyOnWriteArraySet = nVar.f16509c;
                int i13 = message.what;
                if (i13 == 1) {
                    nVar.f16516j = Collections.unmodifiableList((List) message.obj);
                    boolean d7 = nVar.d();
                    Iterator it = copyOnWriteArraySet.iterator();
                    if (it.hasNext()) {
                        throw C.h(it);
                    }
                    if (d7) {
                        nVar.a();
                    }
                } else if (i13 == 2) {
                    int i14 = message.arg1;
                    int i15 = message.arg2;
                    int i16 = nVar.f16510d - i14;
                    nVar.f16510d = i16;
                    if (i15 == 0 && i16 == 0) {
                        Iterator it2 = copyOnWriteArraySet.iterator();
                        if (it2.hasNext()) {
                            throw C.h(it2);
                        }
                    }
                } else {
                    if (i13 != 3) {
                        throw new IllegalStateException();
                    }
                    k kVar = (k) message.obj;
                    nVar.f16516j = Collections.unmodifiableList(kVar.f16484b);
                    boolean d8 = nVar.d();
                    if (kVar.f16483a) {
                        Iterator it3 = copyOnWriteArraySet.iterator();
                        if (it3.hasNext()) {
                            throw C.h(it3);
                        }
                    } else {
                        Iterator it4 = copyOnWriteArraySet.iterator();
                        if (it4.hasNext()) {
                            throw C.h(it4);
                        }
                    }
                    if (d8) {
                        nVar.a();
                    }
                }
                return true;
        }
    }
}
