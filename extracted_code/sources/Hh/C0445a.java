package Hh;

import android.content.Context;
import android.graphics.Matrix;
import android.util.LongSparseArray;
import android.view.InputDevice;
import android.view.MotionEvent;
import android.view.ViewConfiguration;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.HashMap;
import java.util.PriorityQueue;

/* renamed from: Hh.a, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0445a {

    /* renamed from: e, reason: collision with root package name */
    public static final Matrix f6545e = new Matrix();

    /* renamed from: a, reason: collision with root package name */
    public final io.flutter.embedding.engine.renderer.i f6546a;

    /* renamed from: b, reason: collision with root package name */
    public final Ae.d f6547b;

    /* renamed from: c, reason: collision with root package name */
    public final boolean f6548c;

    /* renamed from: d, reason: collision with root package name */
    public final HashMap f6549d = new HashMap();

    public C0445a(io.flutter.embedding.engine.renderer.i iVar, boolean z5) {
        this.f6546a = iVar;
        if (Ae.d.f802c == null) {
            Ae.d.f802c = new Ae.d(10);
        }
        this.f6547b = Ae.d.f802c;
        this.f6548c = z5;
    }

    public static int b(int i10) {
        if (i10 == 0) {
            return 4;
        }
        if (i10 != 1) {
            if (i10 == 5) {
                return 4;
            }
            if (i10 != 6) {
                if (i10 == 2) {
                    return 5;
                }
                if (i10 != 7) {
                    if (i10 == 3) {
                        return 0;
                    }
                    if (i10 != 8) {
                        return -1;
                    }
                }
                return 3;
            }
        }
        return 6;
    }

    public final void a(MotionEvent motionEvent, int i10, int i11, int i12, Matrix matrix, ByteBuffer byteBuffer, Context context) {
        int i13;
        int i14;
        long j10;
        int i15;
        long j11;
        long j12;
        double d7;
        double d8;
        double d10;
        double d11;
        double d12;
        double d13;
        InputDevice.MotionRange motionRange;
        long j13;
        long j14;
        if (i11 == -1) {
            return;
        }
        int i16 = 3;
        int pointerId = (motionEvent.getPointerId(i10) << 3) | (motionEvent.getToolType(i10) & 7);
        int toolType = motionEvent.getToolType(i10);
        if (toolType == 1) {
            i16 = 0;
        } else if (toolType == 2) {
            i16 = 2;
        } else if (toolType == 3) {
            i16 = 1;
        } else if (toolType != 4) {
            i16 = 5;
        }
        float[] fArr = {motionEvent.getX(i10), motionEvent.getY(i10)};
        matrix.mapPoints(fArr);
        HashMap hashMap = this.f6549d;
        if (i16 == 1) {
            i13 = 0;
            i14 = 1;
            j10 = motionEvent.getButtonState() & 31;
            if (j10 == 0 && motionEvent.getSource() == 8194 && i11 == 4) {
                hashMap.put(Integer.valueOf(pointerId), fArr);
            }
        } else {
            i13 = 0;
            i14 = 1;
            j10 = i16 == 2 ? (motionEvent.getButtonState() >> 4) & 15 : 0L;
        }
        boolean containsKey = hashMap.containsKey(Integer.valueOf(pointerId));
        if (containsKey) {
            i15 = i11 == 4 ? 7 : i11 == 5 ? 8 : (i11 == 6 || i11 == 0) ? 9 : -1;
            if (i15 == -1) {
                return;
            }
        } else {
            i15 = -1;
        }
        if (this.f6548c) {
            Ae.d dVar = this.f6547b;
            dVar.getClass();
            K b7 = K.b();
            MotionEvent obtain = MotionEvent.obtain(motionEvent);
            LongSparseArray longSparseArray = (LongSparseArray) dVar.f803a;
            j11 = j10;
            j13 = b7.f6538a;
            longSparseArray.put(j13, obtain);
            PriorityQueue priorityQueue = (PriorityQueue) dVar.f804b;
            j14 = b7.f6538a;
            priorityQueue.add(Long.valueOf(j14));
            j12 = b7.d();
        } else {
            j11 = j10;
            j12 = 0;
        }
        int i17 = motionEvent.getActionMasked() == 8 ? i14 : i13;
        long eventTime = motionEvent.getEventTime() * 1000;
        byteBuffer.putLong(j12);
        byteBuffer.putLong(eventTime);
        if (containsKey) {
            byteBuffer.putLong(i15);
            byteBuffer.putLong(4L);
        } else {
            byteBuffer.putLong(i11);
            byteBuffer.putLong(i16);
        }
        byteBuffer.putLong(i17);
        byteBuffer.putLong(pointerId);
        byteBuffer.putLong(0L);
        if (containsKey) {
            float[] fArr2 = (float[]) hashMap.get(Integer.valueOf(pointerId));
            byteBuffer.putDouble(fArr2[i13]);
            byteBuffer.putDouble(fArr2[i14]);
        } else {
            byteBuffer.putDouble(fArr[i13]);
            byteBuffer.putDouble(fArr[i14]);
        }
        byteBuffer.putDouble(0.0d);
        byteBuffer.putDouble(0.0d);
        byteBuffer.putLong(j11);
        byteBuffer.putLong(0L);
        byteBuffer.putLong(0L);
        byteBuffer.putDouble(motionEvent.getPressure(i10));
        if (motionEvent.getDevice() == null || (motionRange = motionEvent.getDevice().getMotionRange(2)) == null) {
            d7 = 0.0d;
            d8 = 1.0d;
        } else {
            d7 = motionRange.getMin();
            d8 = motionRange.getMax();
        }
        byteBuffer.putDouble(d7);
        byteBuffer.putDouble(d8);
        if (i16 == 2) {
            byteBuffer.putDouble(motionEvent.getAxisValue(24, i10));
            d10 = 0.0d;
            byteBuffer.putDouble(0.0d);
        } else {
            d10 = 0.0d;
            byteBuffer.putDouble(0.0d);
            byteBuffer.putDouble(0.0d);
        }
        byteBuffer.putDouble(motionEvent.getSize(i10));
        byteBuffer.putDouble(motionEvent.getToolMajor(i10));
        byteBuffer.putDouble(motionEvent.getToolMinor(i10));
        byteBuffer.putDouble(d10);
        byteBuffer.putDouble(d10);
        byteBuffer.putDouble(motionEvent.getAxisValue(8, i10));
        if (i16 == 2) {
            byteBuffer.putDouble(motionEvent.getAxisValue(25, i10));
        } else {
            byteBuffer.putDouble(d10);
        }
        byteBuffer.putLong(i12);
        if (i17 == i14) {
            if (context != null) {
                d12 = ViewConfiguration.get(context).getScaledHorizontalScrollFactor();
                d13 = ViewConfiguration.get(context).getScaledVerticalScrollFactor();
            } else {
                d12 = 48.0d;
                d13 = 48.0d;
            }
            byteBuffer.putDouble(d12 * (-motionEvent.getAxisValue(10, i10)));
            byteBuffer.putDouble(d13 * (-motionEvent.getAxisValue(9, i10)));
        } else {
            byteBuffer.putDouble(0.0d);
            byteBuffer.putDouble(0.0d);
        }
        if (containsKey) {
            float[] fArr3 = (float[]) hashMap.get(Integer.valueOf(pointerId));
            byteBuffer.putDouble(fArr[i13] - fArr3[i13]);
            byteBuffer.putDouble(fArr[1] - fArr3[1]);
            d11 = 0.0d;
        } else {
            d11 = 0.0d;
            byteBuffer.putDouble(0.0d);
            byteBuffer.putDouble(0.0d);
        }
        byteBuffer.putDouble(d11);
        byteBuffer.putDouble(d11);
        byteBuffer.putDouble(1.0d);
        byteBuffer.putDouble(d11);
        byteBuffer.putLong(0L);
        if (containsKey && i15 == 9) {
            hashMap.remove(Integer.valueOf(pointerId));
        }
    }

    public final void c(MotionEvent motionEvent, Matrix matrix) {
        int actionMasked = motionEvent.getActionMasked();
        int b7 = b(motionEvent.getActionMasked());
        char c2 = 5;
        boolean z5 = actionMasked == 0 || actionMasked == 5;
        boolean z6 = !z5 && (actionMasked == 1 || actionMasked == 6);
        int toolType = motionEvent.getToolType(motionEvent.getActionIndex());
        if (toolType == 1) {
            c2 = 0;
        } else if (toolType == 2) {
            c2 = 2;
        } else if (toolType == 3) {
            c2 = 1;
        } else if (toolType == 4) {
            c2 = 3;
        }
        int i10 = (z6 && c2 == 0) ? 1 : 0;
        int pointerCount = motionEvent.getPointerCount();
        ByteBuffer allocateDirect = ByteBuffer.allocateDirect((pointerCount + i10) * 288);
        allocateDirect.order(ByteOrder.LITTLE_ENDIAN);
        if (z5) {
            a(motionEvent, motionEvent.getActionIndex(), b7, 0, matrix, allocateDirect, null);
        } else if (z6) {
            for (int i11 = 0; i11 < pointerCount; i11++) {
                if (i11 != motionEvent.getActionIndex() && motionEvent.getToolType(i11) == 1) {
                    a(motionEvent, i11, 5, 1, matrix, allocateDirect, null);
                }
            }
            a(motionEvent, motionEvent.getActionIndex(), b7, 0, matrix, allocateDirect, null);
            if (i10 != 0) {
                a(motionEvent, motionEvent.getActionIndex(), 2, 0, matrix, allocateDirect, null);
            }
        } else {
            for (int i12 = 0; i12 < pointerCount; i12++) {
                a(motionEvent, i12, b7, (pointerCount << 8) | 2, matrix, allocateDirect, null);
            }
        }
        if (allocateDirect.position() % 288 != 0) {
            throw new AssertionError("Packet position is not on field boundary");
        }
        this.f6546a.f47321a.dispatchPointerDataPacket(allocateDirect, allocateDirect.position());
    }
}
