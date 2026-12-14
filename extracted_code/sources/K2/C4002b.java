package k2;

import Rh.C;
import j$.io.DesugarInputStream;
import j$.io.InputStreamRetargetInterface;
import java.io.ByteArrayInputStream;
import java.io.DataInput;
import java.io.DataInputStream;
import java.io.EOFException;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.nio.ByteOrder;
import org.chromium.net.impl.JavaUploadDataSinkBase;

/* renamed from: k2.b, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public class C4002b extends InputStream implements DataInput, InputStreamRetargetInterface {

    /* renamed from: a, reason: collision with root package name */
    public final DataInputStream f50313a;

    /* renamed from: b, reason: collision with root package name */
    public int f50314b;

    /* renamed from: c, reason: collision with root package name */
    public ByteOrder f50315c;

    /* renamed from: d, reason: collision with root package name */
    public byte[] f50316d;

    /* renamed from: e, reason: collision with root package name */
    public final int f50317e;

    public C4002b(byte[] bArr) {
        this(new ByteArrayInputStream(bArr), ByteOrder.BIG_ENDIAN);
        this.f50317e = bArr.length;
    }

    public final void a(int i10) {
        int i11 = 0;
        while (i11 < i10) {
            int i12 = i10 - i11;
            DataInputStream dataInputStream = this.f50313a;
            int skip = (int) dataInputStream.skip(i12);
            if (skip <= 0) {
                if (this.f50316d == null) {
                    this.f50316d = new byte[JavaUploadDataSinkBase.DEFAULT_UPLOAD_BUFFER_SIZE];
                }
                skip = dataInputStream.read(this.f50316d, 0, Math.min(JavaUploadDataSinkBase.DEFAULT_UPLOAD_BUFFER_SIZE, i12));
                if (skip == -1) {
                    throw new EOFException(C.j(i10, "Reached EOF while skipping ", " bytes."));
                }
            }
            i11 += skip;
        }
        this.f50314b += i11;
    }

    @Override // java.io.InputStream
    public final int available() {
        return this.f50313a.available();
    }

    @Override // java.io.InputStream
    public final void mark(int i10) {
        throw new UnsupportedOperationException("Mark is currently unsupported");
    }

    @Override // java.io.InputStream
    public final int read() {
        this.f50314b++;
        return this.f50313a.read();
    }

    @Override // java.io.DataInput
    public final boolean readBoolean() {
        this.f50314b++;
        return this.f50313a.readBoolean();
    }

    @Override // java.io.DataInput
    public final byte readByte() {
        this.f50314b++;
        int read = this.f50313a.read();
        if (read >= 0) {
            return (byte) read;
        }
        throw new EOFException();
    }

    @Override // java.io.DataInput
    public final char readChar() {
        this.f50314b += 2;
        return this.f50313a.readChar();
    }

    @Override // java.io.DataInput
    public final double readDouble() {
        return Double.longBitsToDouble(readLong());
    }

    @Override // java.io.DataInput
    public final float readFloat() {
        return Float.intBitsToFloat(readInt());
    }

    @Override // java.io.DataInput
    public final void readFully(byte[] bArr, int i10, int i11) {
        this.f50314b += i11;
        this.f50313a.readFully(bArr, i10, i11);
    }

    @Override // java.io.DataInput
    public final int readInt() {
        this.f50314b += 4;
        DataInputStream dataInputStream = this.f50313a;
        int read = dataInputStream.read();
        int read2 = dataInputStream.read();
        int read3 = dataInputStream.read();
        int read4 = dataInputStream.read();
        if ((read | read2 | read3 | read4) < 0) {
            throw new EOFException();
        }
        ByteOrder byteOrder = this.f50315c;
        if (byteOrder == ByteOrder.LITTLE_ENDIAN) {
            return (read4 << 24) + (read3 << 16) + (read2 << 8) + read;
        }
        if (byteOrder == ByteOrder.BIG_ENDIAN) {
            return (read << 24) + (read2 << 16) + (read3 << 8) + read4;
        }
        throw new IOException("Invalid byte order: " + this.f50315c);
    }

    @Override // java.io.DataInput
    public final String readLine() {
        return null;
    }

    @Override // java.io.DataInput
    public final long readLong() {
        long j10;
        long j11;
        this.f50314b += 8;
        DataInputStream dataInputStream = this.f50313a;
        int read = dataInputStream.read();
        int read2 = dataInputStream.read();
        int read3 = dataInputStream.read();
        int read4 = dataInputStream.read();
        int read5 = dataInputStream.read();
        int read6 = dataInputStream.read();
        int read7 = dataInputStream.read();
        int read8 = dataInputStream.read();
        if ((read | read2 | read3 | read4 | read5 | read6 | read7 | read8) < 0) {
            throw new EOFException();
        }
        ByteOrder byteOrder = this.f50315c;
        if (byteOrder == ByteOrder.LITTLE_ENDIAN) {
            j10 = (read8 << 56) + (read7 << 48) + (read6 << 40) + (read5 << 32) + (read4 << 24) + (read3 << 16) + (read2 << 8);
            j11 = read;
        } else {
            if (byteOrder != ByteOrder.BIG_ENDIAN) {
                throw new IOException("Invalid byte order: " + this.f50315c);
            }
            j10 = (read << 56) + (read2 << 48) + (read3 << 40) + (read4 << 32) + (read5 << 24) + (read6 << 16) + (read7 << 8);
            j11 = read8;
        }
        return j10 + j11;
    }

    @Override // java.io.DataInput
    public final short readShort() {
        this.f50314b += 2;
        DataInputStream dataInputStream = this.f50313a;
        int read = dataInputStream.read();
        int read2 = dataInputStream.read();
        if ((read | read2) < 0) {
            throw new EOFException();
        }
        ByteOrder byteOrder = this.f50315c;
        if (byteOrder == ByteOrder.LITTLE_ENDIAN) {
            return (short) ((read2 << 8) + read);
        }
        if (byteOrder == ByteOrder.BIG_ENDIAN) {
            return (short) ((read << 8) + read2);
        }
        throw new IOException("Invalid byte order: " + this.f50315c);
    }

    @Override // java.io.DataInput
    public final String readUTF() {
        this.f50314b += 2;
        return this.f50313a.readUTF();
    }

    @Override // java.io.DataInput
    public final int readUnsignedByte() {
        this.f50314b++;
        return this.f50313a.readUnsignedByte();
    }

    @Override // java.io.DataInput
    public final int readUnsignedShort() {
        this.f50314b += 2;
        DataInputStream dataInputStream = this.f50313a;
        int read = dataInputStream.read();
        int read2 = dataInputStream.read();
        if ((read | read2) < 0) {
            throw new EOFException();
        }
        ByteOrder byteOrder = this.f50315c;
        if (byteOrder == ByteOrder.LITTLE_ENDIAN) {
            return (read2 << 8) + read;
        }
        if (byteOrder == ByteOrder.BIG_ENDIAN) {
            return (read << 8) + read2;
        }
        throw new IOException("Invalid byte order: " + this.f50315c);
    }

    @Override // java.io.InputStream
    public final void reset() {
        throw new UnsupportedOperationException("Reset is currently unsupported");
    }

    @Override // java.io.DataInput
    public final int skipBytes(int i10) {
        throw new UnsupportedOperationException("skipBytes is currently unsupported");
    }

    @Override // java.io.InputStream, j$.io.InputStreamRetargetInterface
    public /* synthetic */ long transferTo(OutputStream outputStream) {
        return DesugarInputStream.transferTo(this, outputStream);
    }

    public C4002b(InputStream inputStream) {
        this(inputStream, ByteOrder.BIG_ENDIAN);
    }

    @Override // java.io.InputStream
    public final int read(byte[] bArr, int i10, int i11) {
        int read = this.f50313a.read(bArr, i10, i11);
        this.f50314b += read;
        return read;
    }

    @Override // java.io.DataInput
    public final void readFully(byte[] bArr) {
        this.f50314b += bArr.length;
        this.f50313a.readFully(bArr);
    }

    public C4002b(InputStream inputStream, ByteOrder byteOrder) {
        DataInputStream dataInputStream = new DataInputStream(inputStream);
        this.f50313a = dataInputStream;
        dataInputStream.mark(0);
        this.f50314b = 0;
        this.f50315c = byteOrder;
        this.f50317e = inputStream instanceof C4002b ? ((C4002b) inputStream).f50317e : -1;
    }
}
