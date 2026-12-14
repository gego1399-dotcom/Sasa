package V2;

import C2.AbstractC0209b;
import C2.P;
import android.content.ContentValues;
import android.database.Cursor;
import android.database.SQLException;
import android.database.sqlite.SQLiteException;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Message;
import androidx.media3.common.StreamKey;
import androidx.media3.exoplayer.offline.DownloadRequest;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes3.dex */
public final class l extends Handler {

    /* renamed from: a, reason: collision with root package name */
    public final HandlerThread f16485a;

    /* renamed from: b, reason: collision with root package name */
    public final C0969a f16486b;

    /* renamed from: c, reason: collision with root package name */
    public final androidx.media3.exoplayer.offline.a f16487c;

    /* renamed from: d, reason: collision with root package name */
    public final Handler f16488d;

    /* renamed from: e, reason: collision with root package name */
    public final ArrayList f16489e;

    /* renamed from: f, reason: collision with root package name */
    public final HashMap f16490f;

    /* renamed from: g, reason: collision with root package name */
    public int f16491g;

    /* renamed from: h, reason: collision with root package name */
    public boolean f16492h;

    /* renamed from: i, reason: collision with root package name */
    public int f16493i;

    /* renamed from: j, reason: collision with root package name */
    public int f16494j;

    /* renamed from: k, reason: collision with root package name */
    public int f16495k;

    /* renamed from: l, reason: collision with root package name */
    public boolean f16496l;

    public l(HandlerThread handlerThread, C0969a c0969a, androidx.media3.exoplayer.offline.a aVar, Handler handler, int i10, int i11, boolean z5) {
        super(handlerThread.getLooper());
        this.f16485a = handlerThread;
        this.f16486b = c0969a;
        this.f16487c = aVar;
        this.f16488d = handler;
        this.f16493i = i10;
        this.f16494j = i11;
        this.f16492h = z5;
        this.f16489e = new ArrayList();
        this.f16490f = new HashMap();
    }

    public static C0970b a(C0970b c0970b, int i10, int i11) {
        return new C0970b(c0970b.f16448a, i10, c0970b.f16450c, System.currentTimeMillis(), c0970b.f16452e, i11, 0, c0970b.f16455h);
    }

    public final C0970b b(String str, boolean z5) {
        int c2 = c(str);
        if (c2 != -1) {
            return (C0970b) this.f16489e.get(c2);
        }
        if (!z5) {
            return null;
        }
        try {
            return this.f16486b.d(str);
        } catch (IOException e10) {
            AbstractC0209b.d("DownloadManager", "Failed to load download: " + str, e10);
            return null;
        }
    }

    public final int c(String str) {
        int i10 = 0;
        while (true) {
            ArrayList arrayList = this.f16489e;
            if (i10 >= arrayList.size()) {
                return -1;
            }
            if (((C0970b) arrayList.get(i10)).f16448a.f21841a.equals(str)) {
                return i10;
            }
            i10++;
        }
    }

    public final void d(C0970b c0970b) {
        int i10 = c0970b.f16449b;
        P4.y.x((i10 == 3 || i10 == 4) ? false : true);
        int c2 = c(c0970b.f16448a.f21841a);
        ArrayList arrayList = this.f16489e;
        if (c2 == -1) {
            arrayList.add(c0970b);
            Collections.sort(arrayList, new I3.d(13));
        } else {
            boolean z5 = c0970b.f16450c != ((C0970b) arrayList.get(c2)).f16450c;
            arrayList.set(c2, c0970b);
            if (z5) {
                Collections.sort(arrayList, new I3.d(13));
            }
        }
        try {
            this.f16486b.i(c0970b);
        } catch (IOException e10) {
            AbstractC0209b.d("DownloadManager", "Failed to update index.", e10);
        }
        this.f16488d.obtainMessage(3, new k(c0970b, false, new ArrayList(arrayList), null)).sendToTarget();
    }

    public final C0970b e(C0970b c0970b, int i10, int i11) {
        P4.y.x((i10 == 3 || i10 == 4) ? false : true);
        C0970b a2 = a(c0970b, i10, i11);
        d(a2);
        return a2;
    }

    public final void f(C0970b c0970b, int i10) {
        if (i10 == 0) {
            if (c0970b.f16449b == 1) {
                e(c0970b, 0, 0);
            }
        } else if (i10 != c0970b.f16453f) {
            int i11 = c0970b.f16449b;
            if (i11 == 0 || i11 == 2) {
                i11 = 1;
            }
            d(new C0970b(c0970b.f16448a, i11, c0970b.f16450c, System.currentTimeMillis(), c0970b.f16452e, i10, 0, c0970b.f16455h));
        }
    }

    public final void g() {
        int i10 = 0;
        int i11 = 0;
        while (true) {
            ArrayList arrayList = this.f16489e;
            if (i10 >= arrayList.size()) {
                return;
            }
            C0970b c0970b = (C0970b) arrayList.get(i10);
            DownloadRequest downloadRequest = c0970b.f16448a;
            String str = downloadRequest.f21841a;
            HashMap hashMap = this.f16490f;
            m mVar = (m) hashMap.get(str);
            int i12 = c0970b.f16449b;
            androidx.media3.exoplayer.offline.a aVar = this.f16487c;
            if (i12 != 0) {
                if (i12 != 1) {
                    if (i12 == 2) {
                        mVar.getClass();
                        P4.y.x(!mVar.f16500d);
                        if (this.f16492h || this.f16491g != 0 || i11 >= this.f16493i) {
                            e(c0970b, 0, 0);
                            mVar.a(false);
                        }
                    } else {
                        if (i12 != 5 && i12 != 7) {
                            throw new IllegalStateException();
                        }
                        if (mVar != null) {
                            if (!mVar.f16500d) {
                                mVar.a(false);
                            }
                        } else if (!this.f16496l) {
                            m mVar2 = new m(c0970b.f16448a, aVar.a(downloadRequest), c0970b.f16455h, true, this.f16494j, this);
                            hashMap.put(downloadRequest.f21841a, mVar2);
                            this.f16496l = true;
                            mVar2.start();
                        }
                    }
                } else if (mVar != null) {
                    P4.y.x(!mVar.f16500d);
                    mVar.a(false);
                }
            } else if (mVar != null) {
                P4.y.x(!mVar.f16500d);
                mVar.a(false);
            } else if (this.f16492h || this.f16491g != 0 || this.f16495k >= this.f16493i) {
                mVar = null;
            } else {
                C0970b e10 = e(c0970b, 2, 0);
                DownloadRequest downloadRequest2 = e10.f16448a;
                m mVar3 = new m(e10.f16448a, aVar.a(downloadRequest2), e10.f16455h, false, this.f16494j, this);
                hashMap.put(downloadRequest2.f21841a, mVar3);
                int i13 = this.f16495k;
                this.f16495k = i13 + 1;
                if (i13 == 0) {
                    sendEmptyMessageDelayed(12, 5000L);
                }
                mVar3.start();
                mVar = mVar3;
            }
            if (mVar != null && !mVar.f16500d) {
                i11++;
            }
            i10++;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v10, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r4v11 */
    /* JADX WARN: Type inference failed for: r4v14, types: [java.util.ArrayList] */
    @Override // android.os.Handler
    public final void handleMessage(Message message) {
        Rf.a aVar;
        Cursor cursor;
        List list;
        C0969a c0969a;
        String str;
        int i10 = 7;
        Rf.a aVar2 = null;
        r10 = 0;
        int i11 = 0;
        switch (message.what) {
            case 1:
                int i12 = message.arg1;
                C0969a c0969a2 = this.f16486b;
                ArrayList arrayList = this.f16489e;
                this.f16491g = i12;
                try {
                    try {
                        c0969a2.k();
                        c0969a2.b();
                        aVar = new Rf.a(c0969a2.c(C0969a.g(0, 1, 2, 5, 7), null), r11);
                    } catch (Throwable th2) {
                        th = th2;
                    }
                } catch (IOException e10) {
                    e = e10;
                }
                while (true) {
                    try {
                        cursor = (Cursor) aVar.f14437b;
                    } catch (IOException e11) {
                        e = e11;
                        aVar2 = aVar;
                        AbstractC0209b.d("DownloadManager", "Failed to load index.", e);
                        arrayList.clear();
                        P.h(aVar2);
                        this.f16488d.obtainMessage(1, new ArrayList(arrayList)).sendToTarget();
                        g();
                        i11 = 1;
                        this.f16488d.obtainMessage(2, i11, this.f16490f.size()).sendToTarget();
                        return;
                    } catch (Throwable th3) {
                        th = th3;
                        aVar2 = aVar;
                        P.h(aVar2);
                        throw th;
                    }
                    if (!cursor.moveToPosition(cursor.getPosition() + 1)) {
                        P.h(aVar);
                        this.f16488d.obtainMessage(1, new ArrayList(arrayList)).sendToTarget();
                        g();
                        i11 = 1;
                        this.f16488d.obtainMessage(2, i11, this.f16490f.size()).sendToTarget();
                        return;
                    }
                    arrayList.add(C0969a.e((Cursor) aVar.f14437b));
                }
            case 2:
                this.f16492h = message.arg1 != 0;
                g();
                i11 = 1;
                this.f16488d.obtainMessage(2, i11, this.f16490f.size()).sendToTarget();
                return;
            case 3:
                this.f16491g = message.arg1;
                g();
                i11 = 1;
                this.f16488d.obtainMessage(2, i11, this.f16490f.size()).sendToTarget();
                return;
            case 4:
                String str2 = (String) message.obj;
                int i13 = message.arg1;
                C0969a c0969a3 = this.f16486b;
                ArrayList arrayList2 = this.f16489e;
                if (str2 == null) {
                    for (int i14 = 0; i14 < arrayList2.size(); i14++) {
                        f((C0970b) arrayList2.get(i14), i13);
                    }
                    try {
                        c0969a3.b();
                        try {
                            ContentValues contentValues = new ContentValues();
                            contentValues.put("stop_reason", Integer.valueOf(i13));
                            c0969a3.f16445a.getWritableDatabase().update("ExoPlayerDownloads", contentValues, C0969a.f16443d, null);
                        } catch (SQLException e12) {
                            throw new E2.a(e12);
                        }
                    } catch (IOException e13) {
                        AbstractC0209b.d("DownloadManager", "Failed to set manual stop reason", e13);
                    }
                } else {
                    C0970b b7 = b(str2, false);
                    if (b7 != null) {
                        f(b7, i13);
                    } else {
                        try {
                            c0969a3.m(i13, str2);
                        } catch (IOException e14) {
                            AbstractC0209b.d("DownloadManager", "Failed to set manual stop reason: ".concat(str2), e14);
                        }
                    }
                }
                g();
                i11 = 1;
                this.f16488d.obtainMessage(2, i11, this.f16490f.size()).sendToTarget();
                return;
            case 5:
                this.f16493i = message.arg1;
                g();
                i11 = 1;
                this.f16488d.obtainMessage(2, i11, this.f16490f.size()).sendToTarget();
                return;
            case 6:
                this.f16494j = message.arg1;
                i11 = 1;
                this.f16488d.obtainMessage(2, i11, this.f16490f.size()).sendToTarget();
                return;
            case 7:
                DownloadRequest downloadRequest = (DownloadRequest) message.obj;
                int i15 = message.arg1;
                C0970b b8 = b(downloadRequest.f21841a, true);
                long currentTimeMillis = System.currentTimeMillis();
                if (b8 != null) {
                    int i16 = b8.f16449b;
                    long j10 = (i16 == 5 || i16 == 3 || i16 == 4) ? currentTimeMillis : b8.f16450c;
                    if (i16 != 5 && i16 != 7) {
                        i10 = i15 != 0 ? 1 : 0;
                    }
                    DownloadRequest downloadRequest2 = b8.f16448a;
                    String str3 = downloadRequest2.f21841a;
                    String str4 = downloadRequest.f21841a;
                    List list2 = downloadRequest.f21844d;
                    P4.y.k(str3.equals(str4));
                    List list3 = downloadRequest2.f21844d;
                    if (list3.isEmpty() || list2.isEmpty()) {
                        list = Collections.EMPTY_LIST;
                    } else {
                        list = new ArrayList(list3);
                        for (int i17 = 0; i17 < list2.size(); i17++) {
                            StreamKey streamKey = (StreamKey) list2.get(i17);
                            if (!list.contains(streamKey)) {
                                list.add(streamKey);
                            }
                        }
                    }
                    d(new C0970b(new DownloadRequest(downloadRequest2.f21841a, downloadRequest.f21842b, downloadRequest.f21843c, list, downloadRequest.f21845e, downloadRequest.f21846f, downloadRequest.f21847g, downloadRequest.f21848h, downloadRequest.f21849i), i10, j10, currentTimeMillis, i15));
                } else {
                    d(new C0970b(downloadRequest, i15 != 0 ? 1 : 0, currentTimeMillis, currentTimeMillis, i15));
                }
                g();
                i11 = 1;
                this.f16488d.obtainMessage(2, i11, this.f16490f.size()).sendToTarget();
                return;
            case 8:
                String str5 = (String) message.obj;
                C0970b b10 = b(str5, true);
                if (b10 == null) {
                    AbstractC0209b.c("DownloadManager", "Failed to remove nonexistent download: " + str5);
                } else {
                    e(b10, 5, 0);
                    g();
                }
                i11 = 1;
                this.f16488d.obtainMessage(2, i11, this.f16490f.size()).sendToTarget();
                return;
            case 9:
                C0969a c0969a4 = this.f16486b;
                ArrayList arrayList3 = this.f16489e;
                ArrayList arrayList4 = new ArrayList();
                try {
                    c0969a4.b();
                    Cursor c2 = c0969a4.c(C0969a.g(3, 4), null);
                    while (c2.moveToPosition(c2.getPosition() + 1)) {
                        try {
                            arrayList4.add(C0969a.e(c2));
                        } finally {
                        }
                    }
                    c2.close();
                } catch (IOException unused) {
                    AbstractC0209b.c("DownloadManager", "Failed to load downloads.");
                }
                for (int i18 = 0; i18 < arrayList3.size(); i18++) {
                    arrayList3.set(i18, a((C0970b) arrayList3.get(i18), 5, 0));
                }
                for (int i19 = 0; i19 < arrayList4.size(); i19++) {
                    arrayList3.add(a((C0970b) arrayList4.get(i19), 5, 0));
                }
                Collections.sort(arrayList3, new I3.d(13));
                try {
                    c0969a4.l();
                } catch (IOException e15) {
                    AbstractC0209b.d("DownloadManager", "Failed to update index.", e15);
                }
                ArrayList arrayList5 = new ArrayList(arrayList3);
                for (int i20 = 0; i20 < arrayList3.size(); i20++) {
                    this.f16488d.obtainMessage(3, new k((C0970b) arrayList3.get(i20), false, arrayList5, null)).sendToTarget();
                }
                g();
                i11 = 1;
                this.f16488d.obtainMessage(2, i11, this.f16490f.size()).sendToTarget();
                return;
            case 10:
                m mVar = (m) message.obj;
                String str6 = mVar.f16497a.f21841a;
                this.f16490f.remove(str6);
                boolean z5 = mVar.f16500d;
                if (z5) {
                    this.f16496l = false;
                } else {
                    int i21 = this.f16495k - 1;
                    this.f16495k = i21;
                    if (i21 == 0) {
                        removeMessages(12);
                    }
                }
                if (mVar.f16503g) {
                    g();
                } else {
                    Exception exc = mVar.f16504h;
                    if (exc != null) {
                        AbstractC0209b.d("DownloadManager", "Task failed: " + mVar.f16497a + ", " + z5, exc);
                    }
                    C0970b b11 = b(str6, false);
                    b11.getClass();
                    int i22 = b11.f16449b;
                    if (i22 == 2) {
                        P4.y.x(!z5);
                        ArrayList arrayList6 = this.f16489e;
                        C0970b c0970b = new C0970b(b11.f16448a, exc == null ? 3 : 4, b11.f16450c, System.currentTimeMillis(), b11.f16452e, b11.f16453f, exc == null ? 0 : 1, b11.f16455h);
                        arrayList6.remove(c(c0970b.f16448a.f21841a));
                        try {
                            this.f16486b.i(c0970b);
                        } catch (IOException e16) {
                            AbstractC0209b.d("DownloadManager", "Failed to update index.", e16);
                        }
                        this.f16488d.obtainMessage(3, new k(c0970b, false, new ArrayList(arrayList6), exc)).sendToTarget();
                    } else {
                        if (i22 != 5 && i22 != 7) {
                            throw new IllegalStateException();
                        }
                        P4.y.x(z5);
                        ArrayList arrayList7 = this.f16489e;
                        int i23 = b11.f16449b;
                        DownloadRequest downloadRequest3 = b11.f16448a;
                        if (i23 == 7) {
                            int i24 = b11.f16453f;
                            e(b11, i24 == 0 ? 0 : 1, i24);
                            g();
                        } else {
                            arrayList7.remove(c(downloadRequest3.f21841a));
                            try {
                                c0969a = this.f16486b;
                                str = downloadRequest3.f21841a;
                                c0969a.b();
                            } catch (IOException unused2) {
                                AbstractC0209b.c("DownloadManager", "Failed to remove from database");
                            }
                            try {
                                c0969a.f16445a.getWritableDatabase().delete("ExoPlayerDownloads", "id = ?", new String[]{str});
                                this.f16488d.obtainMessage(3, new k(b11, true, new ArrayList(arrayList7), null)).sendToTarget();
                            } catch (SQLiteException e17) {
                                throw new E2.a(e17);
                            }
                        }
                    }
                    g();
                }
                this.f16488d.obtainMessage(2, i11, this.f16490f.size()).sendToTarget();
                return;
            case 11:
                m mVar2 = (m) message.obj;
                int i25 = message.arg1;
                int i26 = message.arg2;
                String str7 = P.f2293a;
                long j11 = ((i25 & 4294967295L) << 32) | (4294967295L & i26);
                C0970b b12 = b(mVar2.f16497a.f21841a, false);
                b12.getClass();
                if (j11 == b12.f16452e || j11 == -1) {
                    return;
                }
                d(new C0970b(b12.f16448a, b12.f16449b, b12.f16450c, System.currentTimeMillis(), j11, b12.f16453f, b12.f16454g, b12.f16455h));
                return;
            case 12:
                ArrayList arrayList8 = this.f16489e;
                for (int i27 = 0; i27 < arrayList8.size(); i27++) {
                    C0970b c0970b2 = (C0970b) arrayList8.get(i27);
                    if (c0970b2.f16449b == 2) {
                        try {
                            this.f16486b.i(c0970b2);
                        } catch (IOException e18) {
                            AbstractC0209b.d("DownloadManager", "Failed to update index.", e18);
                        }
                    }
                }
                sendEmptyMessageDelayed(12, 5000L);
                return;
            case 13:
                Iterator it = this.f16490f.values().iterator();
                while (it.hasNext()) {
                    ((m) it.next()).a(true);
                }
                try {
                    this.f16486b.k();
                } catch (IOException e19) {
                    AbstractC0209b.d("DownloadManager", "Failed to update index.", e19);
                }
                this.f16489e.clear();
                this.f16485a.quit();
                synchronized (this) {
                    notifyAll();
                }
                return;
            default:
                throw new IllegalStateException();
        }
    }
}
