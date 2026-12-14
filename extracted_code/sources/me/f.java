package me;

import g3.n;
import java.nio.ByteBuffer;
import java.nio.channels.WritableByteChannel;
import java.util.Random;
import java.util.concurrent.LinkedBlockingQueue;

/* loaded from: classes3.dex */
public final class f {

    /* renamed from: a, reason: collision with root package name */
    public final LinkedBlockingQueue f51889a;

    /* renamed from: b, reason: collision with root package name */
    public final Random f51890b = new Random();

    /* renamed from: c, reason: collision with root package name */
    public volatile boolean f51891c = false;

    /* renamed from: d, reason: collision with root package name */
    public boolean f51892d = false;

    /* renamed from: e, reason: collision with root package name */
    public final C4252c f51893e;

    /* renamed from: f, reason: collision with root package name */
    public WritableByteChannel f51894f;

    /* renamed from: g, reason: collision with root package name */
    public final Thread f51895g;

    public f(C4252c c4252c, int i10) {
        Thread newThread = C4252c.n.newThread(new n(17, this));
        this.f51895g = newThread;
        C4252c.f51871o.getClass();
        newThread.setName("TubeSockWriter-" + i10);
        this.f51893e = c4252c;
        this.f51889a = new LinkedBlockingQueue();
    }

    public final ByteBuffer a(byte b7, byte[] bArr) {
        int length = bArr.length;
        ByteBuffer allocate = ByteBuffer.allocate(bArr.length + (length < 126 ? 6 : length <= 65535 ? 8 : 14));
        allocate.put((byte) (b7 | Byte.MIN_VALUE));
        if (length < 126) {
            allocate.put((byte) (length | 128));
        } else if (length <= 65535) {
            allocate.put((byte) 254);
            allocate.putShort((short) length);
        } else {
            allocate.put((byte) 255);
            allocate.putInt(0);
            allocate.putInt(length);
        }
        byte[] bArr2 = new byte[4];
        this.f51890b.nextBytes(bArr2);
        allocate.put(bArr2);
        for (int i10 = 0; i10 < bArr.length; i10++) {
            allocate.put((byte) (bArr[i10] ^ bArr2[i10 % 4]));
        }
        allocate.flip();
        return allocate;
    }

    /* JADX WARN: Code restructure failed: missing block: B:13:0x001e, code lost:
    
        r2.f51892d = true;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final synchronized void b(byte r3, byte[] r4) {
        /*
            r2 = this;
            monitor-enter(r2)
            java.nio.ByteBuffer r4 = r2.a(r3, r4)     // Catch: java.lang.Throwable -> L1a
            boolean r0 = r2.f51891c     // Catch: java.lang.Throwable -> L1a
            r1 = 8
            if (r0 == 0) goto L1c
            boolean r0 = r2.f51892d     // Catch: java.lang.Throwable -> L1a
            if (r0 != 0) goto L12
            if (r3 != r1) goto L12
            goto L1c
        L12:
            me.d r3 = new me.d     // Catch: java.lang.Throwable -> L1a
            java.lang.String r4 = "Shouldn't be sending"
            r3.<init>(r4)     // Catch: java.lang.Throwable -> L1a
            throw r3     // Catch: java.lang.Throwable -> L1a
        L1a:
            r3 = move-exception
            goto L28
        L1c:
            if (r3 != r1) goto L21
            r3 = 1
            r2.f51892d = r3     // Catch: java.lang.Throwable -> L1a
        L21:
            java.util.concurrent.LinkedBlockingQueue r3 = r2.f51889a     // Catch: java.lang.Throwable -> L1a
            r3.add(r4)     // Catch: java.lang.Throwable -> L1a
            monitor-exit(r2)
            return
        L28:
            monitor-exit(r2)     // Catch: java.lang.Throwable -> L1a
            throw r3
        */
        throw new UnsupportedOperationException("Method not decompiled: me.f.b(byte, byte[]):void");
    }
}
