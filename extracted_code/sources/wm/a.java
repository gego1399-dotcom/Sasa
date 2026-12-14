package wm;

import java.io.IOException;
import java.lang.ref.SoftReference;
import java.nio.ByteBuffer;
import java.nio.channels.WritableByteChannel;
import org.mp4parser.boxes.sampleentry.SampleEntry;
import um.g;

/* loaded from: classes4.dex */
public final class a implements g {

    /* renamed from: a, reason: collision with root package name */
    public final int f57273a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ b f57274b;

    public a(b bVar, int i10) {
        this.f57274b = bVar;
        this.f57273a = i10;
    }

    @Override // um.g
    public final SampleEntry a() {
        return (SampleEntry) this.f57274b.f57285j.get(r0.f57279d[b.f(r0, this.f57273a)] - 1);
    }

    @Override // um.g
    public final void b(WritableByteChannel writableByteChannel) {
        ByteBuffer a2;
        ByteBuffer byteBuffer;
        synchronized (this) {
            int f6 = b.f(this.f57274b, this.f57273a);
            b bVar = this.f57274b;
            SoftReference softReference = bVar.f57277b[f6];
            int i10 = this.f57273a - (bVar.f57278c[f6] - 1);
            long j10 = f6;
            long[] jArr = bVar.f57281f[zm.a.l(j10)];
            long j11 = jArr[i10];
            if (softReference == null || (a2 = (ByteBuffer) softReference.get()) == null) {
                try {
                    b bVar2 = this.f57274b;
                    a2 = bVar2.f57284i.a(bVar2.f57280e[zm.a.l(j10)], jArr[jArr.length - 1] + this.f57274b.f57282g.getSampleSizeAtIndex((r3 + jArr.length) - 1));
                    this.f57274b.f57277b[f6] = new SoftReference(a2);
                } catch (IOException e10) {
                    b.f57275k.j("", e10);
                    throw new IndexOutOfBoundsException(e10.getMessage());
                }
            }
            byteBuffer = (ByteBuffer) ((ByteBuffer) a2.duplicate().position(zm.a.l(j11))).slice().limit(zm.a.l(this.f57274b.f57282g.getSampleSizeAtIndex(this.f57273a)));
        }
        writableByteChannel.write(byteBuffer);
    }

    @Override // um.g
    public final long getSize() {
        return this.f57274b.f57282g.getSampleSizeAtIndex(this.f57273a);
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("Sample(index: ");
        int i10 = this.f57273a;
        sb2.append(i10);
        sb2.append(" size: ");
        sb2.append(this.f57274b.f57282g.getSampleSizeAtIndex(i10));
        sb2.append(")");
        return sb2.toString();
    }
}
