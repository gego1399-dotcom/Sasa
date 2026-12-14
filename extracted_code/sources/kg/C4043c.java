package kg;

import android.media.AudioDeviceInfo;
import android.media.AudioRecord;
import android.media.MediaFormat;
import android.media.audiofx.AcousticEchoCanceler;
import android.media.audiofx.AutomaticGainControl;
import android.media.audiofx.NoiseSuppressor;
import android.util.Log;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.Iterator;
import java.util.NoSuchElementException;
import kotlin.collections.ArraysKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: kg.c, reason: case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C4043c {

    /* renamed from: a, reason: collision with root package name */
    public final AudioRecord f50678a;

    /* renamed from: b, reason: collision with root package name */
    public final AutomaticGainControl f50679b;

    /* renamed from: c, reason: collision with root package name */
    public final AcousticEchoCanceler f50680c;

    /* renamed from: d, reason: collision with root package name */
    public final NoiseSuppressor f50681d;

    /* renamed from: e, reason: collision with root package name */
    public final int f50682e;

    /* renamed from: f, reason: collision with root package name */
    public double f50683f;

    public C4043c(C4044d c4044d, MediaFormat mediaFormat) {
        int i10;
        AudioDeviceInfo audioDeviceInfo = c4044d.f50687d;
        Intrinsics.d(mediaFormat, "mediaFormat");
        int integer = mediaFormat.getInteger("sample-rate");
        Integer num = c4044d.f50696o;
        if (num != null) {
            i10 = num.intValue();
        } else {
            int minBufferSize = AudioRecord.getMinBufferSize(integer, mediaFormat.getInteger("channel-count") == 1 ? 16 : 12, 2);
            if (minBufferSize == -2 || minBufferSize == -1) {
                throw new Exception("Recording config is not supported by the hardware, or an invalid config was provided.");
            }
            i10 = minBufferSize * 2;
        }
        this.f50682e = i10;
        try {
            AudioRecord audioRecord = new AudioRecord(c4044d.f50695l, integer, mediaFormat.getInteger("channel-count") == 1 ? 16 : 12, 2, this.f50682e);
            if (audioRecord.getState() != 1) {
                throw new Exception("PCM reader failed to initialize.");
            }
            if (audioDeviceInfo != null && !audioRecord.setPreferredDevice(audioDeviceInfo)) {
                Log.w("c", "Unable to set device " + ((Object) audioDeviceInfo.getProductName()));
            }
            this.f50678a = audioRecord;
            this.f50683f = -160.0d;
            if (AutomaticGainControl.isAvailable()) {
                AutomaticGainControl create = AutomaticGainControl.create(audioRecord.getAudioSessionId());
                this.f50679b = create;
                if (create != null) {
                    create.setEnabled(c4044d.f50688e);
                }
            }
            if (AcousticEchoCanceler.isAvailable()) {
                AcousticEchoCanceler create2 = AcousticEchoCanceler.create(audioRecord.getAudioSessionId());
                this.f50680c = create2;
                if (create2 != null) {
                    create2.setEnabled(c4044d.f50689f);
                }
            }
            if (NoiseSuppressor.isAvailable()) {
                NoiseSuppressor create3 = NoiseSuppressor.create(audioRecord.getAudioSessionId());
                this.f50681d = create3;
                if (create3 != null) {
                    create3.setEnabled(c4044d.f50690g);
                }
            }
        } catch (IllegalArgumentException e10) {
            throw new Exception("Unable to instantiate PCM reader.", e10);
        }
    }

    public final byte[] a() {
        int i10 = this.f50682e / 2;
        short[] sArr = new short[i10];
        int read = this.f50678a.read(sArr, 0, i10);
        if (read < 0) {
            StringBuilder sb2 = new StringBuilder("Error when reading audio data:\n");
            if (read == -6) {
                sb2.append("ERROR_DEAD_OBJECT: Object is no longer valid and needs to be recreated.");
            } else if (read == -3) {
                sb2.append("ERROR_INVALID_OPERATION: Failure due to the improper use of a method.");
            } else if (read == -2) {
                sb2.append("ERROR_BAD_VALUE: Failure due to the use of an invalid value.");
            } else if (read != -1) {
                sb2.append("Unknown errorCode: (");
                sb2.append(read);
                sb2.append(")");
            } else {
                sb2.append("ERROR: Generic operation failure");
            }
            String sb3 = sb2.toString();
            Intrinsics.c(sb3, "toString(...)");
            throw new Exception(sb3);
        }
        if (read > 0) {
            Iterator it = ArraysKt.c0(sArr, read).iterator();
            if (!it.hasNext()) {
                throw new NoSuchElementException();
            }
            int abs = Math.abs((int) ((Number) it.next()).shortValue());
            while (it.hasNext()) {
                int abs2 = Math.abs((int) ((Number) it.next()).shortValue());
                if (abs < abs2) {
                    abs = abs2;
                }
            }
            this.f50683f = Math.log10(abs / 32767.0d) * 20;
        }
        ByteBuffer order = ByteBuffer.allocate(read * 2).order(ByteOrder.LITTLE_ENDIAN);
        for (int i11 = 0; i11 < read; i11++) {
            order.putShort(sArr[i11]);
        }
        byte[] array = order.array();
        Intrinsics.c(array, "array(...)");
        return array;
    }

    public final void b() {
        this.f50678a.release();
        AutomaticGainControl automaticGainControl = this.f50679b;
        if (automaticGainControl != null) {
            automaticGainControl.release();
        }
        AcousticEchoCanceler acousticEchoCanceler = this.f50680c;
        if (acousticEchoCanceler != null) {
            acousticEchoCanceler.release();
        }
        NoiseSuppressor noiseSuppressor = this.f50681d;
        if (noiseSuppressor != null) {
            noiseSuppressor.release();
        }
    }
}
