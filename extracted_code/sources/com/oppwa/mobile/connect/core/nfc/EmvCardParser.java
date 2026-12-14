package com.oppwa.mobile.connect.core.nfc;

import Ag.c;
import android.content.Context;
import android.nfc.Tag;
import android.nfc.tech.IsoDep;
import com.oppwa.mobile.connect.R;
import com.oppwa.mobile.connect.core.nfc.exception.EmvCardParserException;
import com.oppwa.mobile.connect.core.nfc.model.CardDetails;
import com.oppwa.mobile.connect.core.nfc.model.EmvFileInfo;
import com.oppwa.mobile.connect.core.nfc.model.EmvTag;
import com.oppwa.mobile.connect.core.nfc.model.apdu.CommandApdu;
import com.oppwa.mobile.connect.core.nfc.model.apdu.CommandFactory;
import com.oppwa.mobile.connect.core.nfc.model.apdu.ResponseApdu;
import com.oppwa.mobile.connect.utils.Logger;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Optional;

/* loaded from: classes4.dex */
public class EmvCardParser {

    /* renamed from: a, reason: collision with root package name */
    private final Context f39440a;

    public static /* synthetic */ class a {

        /* renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f39441a;

        static {
            int[] iArr = new int[EmvTag.values().length];
            f39441a = iArr;
            try {
                iArr[EmvTag.TERMINAL_TRANSACTION_QUALIFIERS.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f39441a[EmvTag.UNPREDICTABLE_NUMBER.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
        }
    }

    public EmvCardParser(Context context) {
        this.f39440a = context;
    }

    private byte a(int i10) {
        return (byte) (((i10 << 3) >> 3) | 4);
    }

    private byte[] c(byte[] bArr) {
        return a(EmvTag.APPLICATION_FILE_LOCATOR, bArr);
    }

    private byte[] d(byte[] bArr) {
        byte[] a2 = a(EmvTag.APPLICATION_IDENTIFIER, bArr);
        if (a2 != null && a2.length != 0) {
            return a2;
        }
        Logger.info("NFCCardReader", "AID not found " + com.oppwa.mobile.connect.core.nfc.a.a(bArr));
        return a2;
    }

    private byte[] f(byte[] bArr) {
        return a(EmvTag.PROCESSING_OPTIONS_DATA_OBJECT_LIST, bArr);
    }

    private byte[] g(byte[] bArr) {
        return a(EmvTag.TRACK_2_EQUIVALENT_DATA, bArr);
    }

    public CardDetails e(byte[] bArr) {
        String a2 = com.oppwa.mobile.connect.core.nfc.a.a(bArr);
        int indexOf = a2.indexOf(68);
        if (indexOf <= 0) {
            return null;
        }
        String substring = a2.substring(0, indexOf);
        int i10 = indexOf + 3;
        String substring2 = i10 < a2.length() ? a2.substring(indexOf + 1, i10) : null;
        int i11 = indexOf + 5;
        return new CardDetails(substring, i11 < a2.length() ? a2.substring(i10, i11) : null, substring2);
    }

    public CardDetails parse(Tag tag) throws EmvCardParserException {
        CardDetails e10;
        try {
            IsoDep isoDep = (IsoDep) Optional.ofNullable(IsoDep.get(tag)).orElseThrow(new c(23));
            try {
                isoDep.connect();
                ResponseApdu b7 = b(isoDep);
                byte[] bArr = null;
                byte[] d7 = b7.isSuccessful() ? d(b7.getData()) : null;
                ResponseApdu a2 = a(isoDep, f((d7 != null ? b(isoDep, d7) : a(isoDep)).getData()));
                if (a2.isSuccessful()) {
                    byte[] g8 = g(a2.getData());
                    if (g8 != null && (e10 = e(g8)) != null) {
                        isoDep.close();
                        return e10;
                    }
                    bArr = c(a2.getData());
                }
                CardDetails a10 = a(isoDep, a(bArr));
                isoDep.close();
                return a10;
            } finally {
            }
        } catch (IOException e11) {
            throw new EmvCardParserException(e11.getMessage(), e11.getCause());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ EmvCardParserException a() {
        return new EmvCardParserException("Failed to get an instance of IsoDep for the given tag.");
    }

    private ResponseApdu b(IsoDep isoDep) throws IOException {
        ResponseApdu a2 = a(isoDep, CommandFactory.createSelectCommand("2PAY.SYS.DDF01".getBytes()));
        if (!a2.isSuccessful()) {
            Logger.info("NFCCardReader", "Failed to send select PPSE " + com.oppwa.mobile.connect.core.nfc.a.a(a2));
        }
        return a2;
    }

    private ResponseApdu a(IsoDep isoDep) throws IOException, EmvCardParserException {
        for (String str : this.f39440a.getResources().getStringArray(R.array.emv_aids_array)) {
            byte[] a2 = com.oppwa.mobile.connect.core.nfc.a.a(str);
            if (a2 != null) {
                ResponseApdu a10 = a(isoDep, CommandFactory.createSelectCommand(a2));
                if (a10.isSuccessful()) {
                    return a10;
                }
            }
        }
        throw new EmvCardParserException("Failed to select AID using predefined list");
    }

    private ResponseApdu b(IsoDep isoDep, byte[] bArr) throws IOException, EmvCardParserException {
        ResponseApdu a2 = a(isoDep, CommandFactory.createSelectCommand(bArr));
        if (a2.isSuccessful()) {
            return a2;
        }
        throw new EmvCardParserException(com.oppwa.mobile.connect.core.nfc.a.a(a2), "Failed to send select AID " + com.oppwa.mobile.connect.core.nfc.a.a(bArr));
    }

    private ResponseApdu a(IsoDep isoDep, byte[] bArr) throws IOException {
        byte[] bArr2;
        if (bArr != null) {
            bArr2 = b(bArr);
        } else {
            bArr2 = new byte[0];
        }
        return a(isoDep, CommandFactory.createGetProcessingOptionsCommand(bArr2));
    }

    private CardDetails a(IsoDep isoDep, List<EmvFileInfo> list) throws IOException {
        Iterator<CommandApdu> it = a(list).iterator();
        byte[] bArr = null;
        byte[] bArr2 = null;
        while (it.hasNext()) {
            ResponseApdu a2 = a(isoDep, it.next());
            if (a2.isSuccessful()) {
                byte[] data = a2.getData();
                if (bArr == null) {
                    bArr = a(EmvTag.PRIMARY_ACCOUNT_NUMBER, data);
                }
                if (bArr2 == null) {
                    bArr2 = a(EmvTag.APPLICATION_EXPIRATION_DATE, data);
                }
                if (bArr != null && bArr2 != null) {
                    return a(bArr, bArr2);
                }
            }
        }
        return null;
    }

    public byte[] b(byte[] bArr) {
        byte[] a2;
        ByteArrayInputStream byteArrayInputStream = new ByteArrayInputStream(bArr);
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        while (byteArrayInputStream.available() > 0) {
            byte read = (byte) byteArrayInputStream.read();
            if (com.oppwa.mobile.connect.core.nfc.a.a(read)) {
                a2 = a(read, (byte) byteArrayInputStream.read(), byteArrayInputStream.read());
            } else {
                a2 = a(read, (byte) 0, byteArrayInputStream.read());
            }
            byteArrayOutputStream.write(a2, 0, a2.length);
        }
        return byteArrayOutputStream.toByteArray();
    }

    private CardDetails a(byte[] bArr, byte[] bArr2) {
        String str;
        String str2;
        if (bArr2.length >= 2) {
            str = com.oppwa.mobile.connect.core.nfc.a.b(bArr2[0]);
            str2 = com.oppwa.mobile.connect.core.nfc.a.b(bArr2[1]);
        } else {
            str = null;
            str2 = null;
        }
        return new CardDetails(com.oppwa.mobile.connect.core.nfc.a.a(bArr), str2, str);
    }

    public List<EmvFileInfo> a(byte[] bArr) {
        LinkedList linkedList = new LinkedList();
        if (bArr != null) {
            ByteArrayInputStream byteArrayInputStream = new ByteArrayInputStream(bArr);
            while (byteArrayInputStream.available() >= 4) {
                byte a2 = a(byteArrayInputStream.read());
                byte read = (byte) byteArrayInputStream.read();
                byte read2 = (byte) byteArrayInputStream.read();
                if (byteArrayInputStream.skip(1L) == 1) {
                    linkedList.add(new EmvFileInfo(a2, read, read2));
                }
            }
        } else {
            for (int i10 = 1; i10 <= 30; i10++) {
                linkedList.add(new EmvFileInfo(a(i10), 1, 8));
            }
        }
        return linkedList;
    }

    public List<CommandApdu> a(List<EmvFileInfo> list) {
        LinkedList linkedList = new LinkedList();
        for (EmvFileInfo emvFileInfo : list) {
            for (int firstRecord = emvFileInfo.getFirstRecord(); firstRecord <= emvFileInfo.getLastRecord(); firstRecord++) {
                linkedList.add(CommandFactory.createReadRecordCommand((byte) firstRecord, emvFileInfo.getSfi()));
            }
        }
        return linkedList;
    }

    private ResponseApdu a(IsoDep isoDep, CommandApdu commandApdu) throws IOException {
        return new ResponseApdu(isoDep.transceive(commandApdu.getBytes()));
    }

    private byte[] a(byte b7, byte b8, int i10) {
        EmvTag valueOf = EmvTag.valueOf(b7, b8);
        if (valueOf != null) {
            int i11 = a.f39441a[valueOf.ordinal()];
            if (i11 == 1) {
                return new byte[]{40, 0, 0, 0};
            }
            if (i11 == 2) {
                return com.oppwa.mobile.connect.core.nfc.a.a(i10);
            }
        }
        return new byte[i10];
    }

    public byte[] a(EmvTag emvTag, byte[] bArr) {
        int read;
        ByteArrayInputStream byteArrayInputStream = new ByteArrayInputStream(bArr);
        while (byteArrayInputStream.available() > 0) {
            byte read2 = (byte) byteArrayInputStream.read();
            byteArrayInputStream.mark(0);
            if (emvTag.getB2() == 0) {
                if (read2 == emvTag.getB1()) {
                    read = byteArrayInputStream.read();
                }
                read = -1;
            } else {
                if (com.oppwa.mobile.connect.core.nfc.a.a(read2) && read2 == emvTag.getB1() && ((byte) byteArrayInputStream.read()) == emvTag.getB2()) {
                    read = byteArrayInputStream.read();
                }
                read = -1;
            }
            if (com.oppwa.mobile.connect.core.nfc.a.a(read, emvTag) && byteArrayInputStream.available() >= read) {
                byte[] bArr2 = new byte[read];
                if (byteArrayInputStream.read(bArr2, 0, read) != -1) {
                    return bArr2;
                }
            }
            byteArrayInputStream.reset();
        }
        return null;
    }
}
