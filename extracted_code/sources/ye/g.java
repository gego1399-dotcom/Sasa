package Ye;

import android.animation.ValueAnimator;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.os.MessageQueue;
import com.huawei.hms.maps.model.BitmapDescriptorFactory;
import java.util.LinkedList;
import java.util.concurrent.locks.Condition;
import java.util.concurrent.locks.ReentrantLock;

/* loaded from: classes3.dex */
public final class g extends Handler implements MessageQueue.IdleHandler {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f18755a = 0;

    /* renamed from: b, reason: collision with root package name */
    public final ReentrantLock f18756b;

    /* renamed from: c, reason: collision with root package name */
    public final Condition f18757c;

    /* renamed from: d, reason: collision with root package name */
    public final LinkedList f18758d;

    /* renamed from: e, reason: collision with root package name */
    public final LinkedList f18759e;

    /* renamed from: f, reason: collision with root package name */
    public final LinkedList f18760f;

    /* renamed from: g, reason: collision with root package name */
    public final LinkedList f18761g;

    /* renamed from: h, reason: collision with root package name */
    public final LinkedList f18762h;

    /* renamed from: i, reason: collision with root package name */
    public boolean f18763i;

    /* renamed from: j, reason: collision with root package name */
    public final /* synthetic */ a f18764j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g(q qVar) {
        super(Looper.getMainLooper());
        this.f18764j = qVar;
        ReentrantLock reentrantLock = new ReentrantLock();
        this.f18756b = reentrantLock;
        this.f18757c = reentrantLock.newCondition();
        this.f18758d = new LinkedList();
        this.f18759e = new LinkedList();
        this.f18760f = new LinkedList();
        this.f18761g = new LinkedList();
        this.f18762h = new LinkedList();
    }

    public void a(boolean z5, e eVar) {
        ReentrantLock reentrantLock = this.f18756b;
        reentrantLock.lock();
        sendEmptyMessage(0);
        if (z5) {
            this.f18759e.add(eVar);
        } else {
            this.f18758d.add(eVar);
        }
        reentrantLock.unlock();
    }

    public void b(boolean z5, n nVar) {
        ReentrantLock reentrantLock = this.f18756b;
        reentrantLock.lock();
        sendEmptyMessage(0);
        if (z5) {
            this.f18759e.add(nVar);
        } else {
            this.f18758d.add(nVar);
        }
        reentrantLock.unlock();
    }

    public final boolean c() {
        boolean z5;
        boolean z6;
        switch (this.f18755a) {
            case 0:
                try {
                    this.f18756b.lock();
                    if (this.f18758d.isEmpty() && this.f18759e.isEmpty() && this.f18761g.isEmpty() && this.f18760f.isEmpty()) {
                        if (this.f18762h.isEmpty()) {
                            z5 = false;
                            return z5;
                        }
                    }
                    z5 = true;
                    return z5;
                } finally {
                }
            default:
                try {
                    this.f18756b.lock();
                    if (this.f18758d.isEmpty() && this.f18759e.isEmpty() && this.f18761g.isEmpty() && this.f18760f.isEmpty()) {
                        if (this.f18762h.isEmpty()) {
                            z6 = false;
                            return z6;
                        }
                    }
                    z6 = true;
                    return z6;
                } finally {
                }
        }
    }

    public final void d() {
        int i10 = this.f18755a;
        LinkedList linkedList = this.f18761g;
        LinkedList linkedList2 = this.f18762h;
        LinkedList linkedList3 = this.f18759e;
        LinkedList linkedList4 = this.f18758d;
        LinkedList linkedList5 = this.f18760f;
        a aVar = this.f18764j;
        switch (i10) {
            case 0:
                k kVar = (k) aVar;
                if (!linkedList.isEmpty()) {
                    lc.f fVar = (lc.f) linkedList.poll();
                    kVar.f18789j.a(fVar);
                    kVar.m.a(fVar);
                    kVar.f18782c.f18006a.g(fVar);
                    break;
                } else if (!linkedList2.isEmpty()) {
                    d dVar = (d) linkedList2.poll();
                    dVar.getClass();
                    ValueAnimator ofFloat = ValueAnimator.ofFloat(BitmapDescriptorFactory.HUE_RED, 1.0f);
                    ofFloat.setInterpolator(k.f18779t);
                    ofFloat.setDuration(dVar.f18748g.f18784e);
                    ofFloat.addUpdateListener(dVar);
                    ofFloat.addListener(dVar);
                    ofFloat.start();
                    break;
                } else if (!linkedList3.isEmpty()) {
                    e.a((e) linkedList3.poll(), this);
                    break;
                } else if (!linkedList4.isEmpty()) {
                    e.a((e) linkedList4.poll(), this);
                    break;
                } else if (!linkedList5.isEmpty()) {
                    lc.f fVar2 = (lc.f) linkedList5.poll();
                    kVar.f18789j.a(fVar2);
                    kVar.m.a(fVar2);
                    kVar.f18782c.f18006a.g(fVar2);
                    break;
                }
                break;
            default:
                q qVar = (q) aVar;
                if (!linkedList.isEmpty()) {
                    lc.f fVar3 = (lc.f) linkedList.poll();
                    qVar.f18824j.k(fVar3);
                    qVar.m.k(fVar3);
                    qVar.f18817c.f18006a.g(fVar3);
                    break;
                } else if (!linkedList2.isEmpty()) {
                    m mVar = (m) linkedList2.poll();
                    mVar.getClass();
                    ValueAnimator ofFloat2 = ValueAnimator.ofFloat(BitmapDescriptorFactory.HUE_RED, 1.0f);
                    ofFloat2.setInterpolator(q.f18814t);
                    ofFloat2.setDuration(mVar.f18804g.f18819e);
                    ofFloat2.addUpdateListener(mVar);
                    ofFloat2.addListener(mVar);
                    ofFloat2.start();
                    break;
                } else if (!linkedList3.isEmpty()) {
                    n.a((n) linkedList3.poll(), this);
                    break;
                } else if (!linkedList4.isEmpty()) {
                    n.a((n) linkedList4.poll(), this);
                    break;
                } else if (!linkedList5.isEmpty()) {
                    lc.f fVar4 = (lc.f) linkedList5.poll();
                    qVar.f18824j.k(fVar4);
                    qVar.m.k(fVar4);
                    qVar.f18817c.f18006a.g(fVar4);
                    break;
                }
                break;
        }
    }

    public final void e(lc.f fVar, boolean z5) {
        switch (this.f18755a) {
            case 0:
                ReentrantLock reentrantLock = this.f18756b;
                reentrantLock.lock();
                sendEmptyMessage(0);
                if (z5) {
                    this.f18761g.add(fVar);
                } else {
                    this.f18760f.add(fVar);
                }
                reentrantLock.unlock();
                break;
            default:
                ReentrantLock reentrantLock2 = this.f18756b;
                reentrantLock2.lock();
                sendEmptyMessage(0);
                if (z5) {
                    this.f18761g.add(fVar);
                } else {
                    this.f18760f.add(fVar);
                }
                reentrantLock2.unlock();
                break;
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    public final void f() {
        switch (this.f18755a) {
            case 0:
                while (c()) {
                    sendEmptyMessage(0);
                    this.f18756b.lock();
                    try {
                        try {
                            if (c()) {
                                this.f18757c.await();
                            }
                        } catch (InterruptedException e10) {
                            throw new RuntimeException(e10);
                        }
                    } finally {
                    }
                }
                return;
            default:
                while (c()) {
                    sendEmptyMessage(0);
                    this.f18756b.lock();
                    try {
                        try {
                            if (c()) {
                                this.f18757c.await();
                            }
                        } catch (InterruptedException e11) {
                            throw new RuntimeException(e11);
                        }
                    } finally {
                    }
                }
                return;
        }
    }

    @Override // android.os.Handler
    public final void handleMessage(Message message) {
        ReentrantLock reentrantLock;
        switch (this.f18755a) {
            case 0:
                if (!this.f18763i) {
                    Looper.myQueue().addIdleHandler(this);
                    this.f18763i = true;
                }
                removeMessages(0);
                reentrantLock = this.f18756b;
                reentrantLock.lock();
                for (int i10 = 0; i10 < 10; i10++) {
                    try {
                        d();
                    } finally {
                        reentrantLock.unlock();
                    }
                }
                if (c()) {
                    sendEmptyMessageDelayed(0, 10L);
                } else {
                    this.f18763i = false;
                    Looper.myQueue().removeIdleHandler(this);
                    this.f18757c.signalAll();
                }
                return;
            default:
                if (!this.f18763i) {
                    Looper.myQueue().addIdleHandler(this);
                    this.f18763i = true;
                }
                removeMessages(0);
                reentrantLock = this.f18756b;
                reentrantLock.lock();
                for (int i11 = 0; i11 < 10; i11++) {
                    try {
                        d();
                    } finally {
                        reentrantLock.unlock();
                    }
                }
                if (c()) {
                    sendEmptyMessageDelayed(0, 10L);
                } else {
                    this.f18763i = false;
                    Looper.myQueue().removeIdleHandler(this);
                    this.f18757c.signalAll();
                }
                return;
        }
    }

    @Override // android.os.MessageQueue.IdleHandler
    public final boolean queueIdle() {
        switch (this.f18755a) {
            case 0:
                sendEmptyMessage(0);
                break;
            default:
                sendEmptyMessage(0);
                break;
        }
        return true;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g(k kVar) {
        super(Looper.getMainLooper());
        this.f18764j = kVar;
        ReentrantLock reentrantLock = new ReentrantLock();
        this.f18756b = reentrantLock;
        this.f18757c = reentrantLock.newCondition();
        this.f18758d = new LinkedList();
        this.f18759e = new LinkedList();
        this.f18760f = new LinkedList();
        this.f18761g = new LinkedList();
        this.f18762h = new LinkedList();
    }
}
