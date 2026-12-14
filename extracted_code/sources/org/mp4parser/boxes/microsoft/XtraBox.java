package org.mp4parser.boxes.microsoft;

import Am.d;
import com.huawei.hms.framework.common.ContainerUtils;
import de.C2959j;
import java.io.UnsupportedEncodingException;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.Date;
import java.util.Hashtable;
import java.util.Iterator;
import java.util.Vector;
import mi.AbstractC4307q;
import org.mp4parser.support.e;

/* loaded from: classes4.dex */
public class XtraBox extends org.mp4parser.support.a {
    private static final long FILETIME_EPOCH_DIFF = 11644473600000L;
    private static final long FILETIME_ONE_MILLISECOND = 10000;
    private static Am.b LOG = null;
    public static final int MP4_XTRA_BT_FILETIME = 21;
    public static final int MP4_XTRA_BT_GUID = 72;
    public static final int MP4_XTRA_BT_INT64 = 19;
    public static final int MP4_XTRA_BT_UNICODE = 8;
    public static final String TYPE = "Xtra";
    private static /* synthetic */ sm.a ajc$tjp_0;
    private static /* synthetic */ sm.a ajc$tjp_1;
    private static /* synthetic */ sm.a ajc$tjp_10;
    private static /* synthetic */ sm.a ajc$tjp_2;
    private static /* synthetic */ sm.a ajc$tjp_3;
    private static /* synthetic */ sm.a ajc$tjp_4;
    private static /* synthetic */ sm.a ajc$tjp_5;
    private static /* synthetic */ sm.a ajc$tjp_6;
    private static /* synthetic */ sm.a ajc$tjp_7;
    private static /* synthetic */ sm.a ajc$tjp_8;
    private static /* synthetic */ sm.a ajc$tjp_9;
    ByteBuffer data;
    private boolean successfulParse;
    Vector<a> tags;

    static {
        ajc$preClinit();
        LOG = d.b(XtraBox.class);
    }

    public XtraBox() {
        super(TYPE);
        this.tags = new Vector<>();
        this.successfulParse = false;
    }

    private static /* synthetic */ void ajc$preClinit() {
        tm.a aVar = new tm.a("XtraBox.java", XtraBox.class);
        ajc$tjp_0 = aVar.e(aVar.d("toString", "org.mp4parser.boxes.microsoft.XtraBox", "", "", "", "java.lang.String"));
        ajc$tjp_1 = aVar.e(aVar.d("getAllTagNames", "org.mp4parser.boxes.microsoft.XtraBox", "", "", "", "[Ljava.lang.String;"));
        ajc$tjp_10 = aVar.e(aVar.d("setTagValue", "org.mp4parser.boxes.microsoft.XtraBox", "java.lang.String:long", "name:value", "", "void"));
        ajc$tjp_2 = aVar.e(aVar.d("getFirstStringValue", "org.mp4parser.boxes.microsoft.XtraBox", "java.lang.String", "name", "", "java.lang.String"));
        ajc$tjp_3 = aVar.e(aVar.d("getFirstDateValue", "org.mp4parser.boxes.microsoft.XtraBox", "java.lang.String", "name", "", "java.util.Date"));
        ajc$tjp_4 = aVar.e(aVar.d("getFirstLongValue", "org.mp4parser.boxes.microsoft.XtraBox", "java.lang.String", "name", "", "java.lang.Long"));
        ajc$tjp_5 = aVar.e(aVar.d("getValues", "org.mp4parser.boxes.microsoft.XtraBox", "java.lang.String", "name", "", "[Ljava.lang.Object;"));
        ajc$tjp_6 = aVar.e(aVar.d("removeTag", "org.mp4parser.boxes.microsoft.XtraBox", "java.lang.String", "name", "", "void"));
        ajc$tjp_7 = aVar.e(aVar.d("setTagValues", "org.mp4parser.boxes.microsoft.XtraBox", "java.lang.String:[Ljava.lang.String;", "name:values", "", "void"));
        ajc$tjp_8 = aVar.e(aVar.d("setTagValue", "org.mp4parser.boxes.microsoft.XtraBox", "java.lang.String:java.lang.String", "name:value", "", "void"));
        ajc$tjp_9 = aVar.e(aVar.d("setTagValue", "org.mp4parser.boxes.microsoft.XtraBox", "java.lang.String:java.util.Date", "name:date", "", "void"));
    }

    private int detailSize() {
        int i10 = 0;
        for (int i11 = 0; i11 < this.tags.size(); i11++) {
            i10 += this.tags.elementAt(i11).b();
        }
        return i10;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static long filetimeToMillis(long j10) {
        return (j10 / FILETIME_ONE_MILLISECOND) - FILETIME_EPOCH_DIFF;
    }

    private a getTagByName(String str) {
        Iterator<a> it = this.tags.iterator();
        while (it.hasNext()) {
            a next = it.next();
            if (next.f53694b.equals(str)) {
                return next;
            }
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static long millisToFiletime(long j10) {
        return (j10 + FILETIME_EPOCH_DIFF) * FILETIME_ONE_MILLISECOND;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static String readAsciiString(ByteBuffer byteBuffer, int i10) {
        byte[] bArr = new byte[i10];
        byteBuffer.get(bArr);
        try {
            return new String(bArr, "US-ASCII");
        } catch (UnsupportedEncodingException e10) {
            throw new RuntimeException("Shouldn't happen", e10);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static String readUtf16String(ByteBuffer byteBuffer, int i10) {
        int i11 = (i10 / 2) - 1;
        char[] cArr = new char[i11];
        for (int i12 = 0; i12 < i11; i12++) {
            cArr[i12] = byteBuffer.getChar();
        }
        byteBuffer.getChar();
        return new String(cArr);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void writeAsciiString(ByteBuffer byteBuffer, String str) {
        try {
            byteBuffer.put(str.getBytes("US-ASCII"));
        } catch (UnsupportedEncodingException e10) {
            throw new RuntimeException("Shouldn't happen", e10);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void writeUtf16String(ByteBuffer byteBuffer, String str) {
        for (char c2 : str.toCharArray()) {
            byteBuffer.putChar(c2);
        }
        byteBuffer.putChar((char) 0);
    }

    @Override // org.mp4parser.support.a
    public void _parseDetails(ByteBuffer byteBuffer) {
        int detailSize;
        int remaining = byteBuffer.remaining();
        this.data = byteBuffer.slice();
        this.successfulParse = false;
        try {
            try {
                this.tags.clear();
                while (byteBuffer.remaining() > 0) {
                    a aVar = new a();
                    a.a(aVar, byteBuffer);
                    this.tags.addElement(aVar);
                }
                detailSize = detailSize();
            } catch (Exception e10) {
                this.successfulParse = false;
                LOG.b(e10.toString(), "Malformed Xtra Tag detected: {}");
                byteBuffer.position(byteBuffer.position() + byteBuffer.remaining());
            }
            if (remaining == detailSize) {
                this.successfulParse = true;
                return;
            }
            throw new RuntimeException("Improperly handled Xtra tag: Calculated sizes don't match ( " + remaining + "/" + detailSize + ")");
        } finally {
            byteBuffer.order(ByteOrder.BIG_ENDIAN);
        }
    }

    public String[] getAllTagNames() {
        AbstractC4307q.k(tm.a.b(ajc$tjp_1, this, this));
        String[] strArr = new String[this.tags.size()];
        for (int i10 = 0; i10 < this.tags.size(); i10++) {
            strArr[i10] = this.tags.elementAt(i10).f53694b;
        }
        return strArr;
    }

    @Override // org.mp4parser.support.a
    public void getContent(ByteBuffer byteBuffer) {
        if (!this.successfulParse) {
            this.data.rewind();
            byteBuffer.put(this.data);
            return;
        }
        for (int i10 = 0; i10 < this.tags.size(); i10++) {
            a elementAt = this.tags.elementAt(i10);
            byteBuffer.putInt(elementAt.b());
            byteBuffer.putInt(elementAt.f53694b.length());
            writeAsciiString(byteBuffer, elementAt.f53694b);
            Vector vector = elementAt.f53695c;
            byteBuffer.putInt(vector.size());
            for (int i11 = 0; i11 < vector.size(); i11++) {
                b bVar = (b) vector.elementAt(i11);
                bVar.getClass();
                try {
                    byteBuffer.putInt(bVar.a());
                    byteBuffer.putShort((short) bVar.f53696a);
                    byteBuffer.order(ByteOrder.LITTLE_ENDIAN);
                    int i12 = bVar.f53696a;
                    if (i12 == 8) {
                        writeUtf16String(byteBuffer, bVar.f53697b);
                    } else if (i12 == 19) {
                        byteBuffer.putLong(bVar.f53698c);
                    } else if (i12 != 21) {
                        byteBuffer.put(bVar.f53699d);
                    } else {
                        byteBuffer.putLong(millisToFiletime(bVar.f53700e.getTime()));
                    }
                    byteBuffer.order(ByteOrder.BIG_ENDIAN);
                } catch (Throwable th2) {
                    byteBuffer.order(ByteOrder.BIG_ENDIAN);
                    throw th2;
                }
            }
        }
    }

    @Override // org.mp4parser.support.a
    public long getContentSize() {
        return this.successfulParse ? detailSize() : this.data.limit();
    }

    public Date getFirstDateValue(String str) {
        C2959j c2 = tm.a.c(ajc$tjp_3, this, this, str);
        e.a().getClass();
        e.b(c2);
        for (Object obj : getValues(str)) {
            if (obj instanceof Date) {
                return (Date) obj;
            }
        }
        return null;
    }

    public Long getFirstLongValue(String str) {
        C2959j c2 = tm.a.c(ajc$tjp_4, this, this, str);
        e.a().getClass();
        e.b(c2);
        for (Object obj : getValues(str)) {
            if (obj instanceof Long) {
                return (Long) obj;
            }
        }
        return null;
    }

    public String getFirstStringValue(String str) {
        C2959j c2 = tm.a.c(ajc$tjp_2, this, this, str);
        e.a().getClass();
        e.b(c2);
        for (Object obj : getValues(str)) {
            if (obj instanceof String) {
                return (String) obj;
            }
        }
        return null;
    }

    public Object[] getValues(String str) {
        AbstractC4307q.k(tm.a.c(ajc$tjp_5, this, this, str));
        a tagByName = getTagByName(str);
        if (tagByName == null) {
            return new Object[0];
        }
        Vector vector = tagByName.f53695c;
        Object[] objArr = new Object[vector.size()];
        for (int i10 = 0; i10 < vector.size(); i10++) {
            b bVar = (b) vector.elementAt(i10);
            int i11 = bVar.f53696a;
            objArr[i10] = i11 != 8 ? i11 != 19 ? i11 != 21 ? bVar.f53699d : bVar.f53700e : new Long(bVar.f53698c) : bVar.f53697b;
        }
        return objArr;
    }

    public void removeTag(String str) {
        AbstractC4307q.k(tm.a.c(ajc$tjp_6, this, this, str));
        a tagByName = getTagByName(str);
        if (tagByName != null) {
            this.tags.remove(tagByName);
        }
    }

    public void setTagValue(String str, long j10) {
        new Long(j10);
        Hashtable hashtable = tm.a.f55272b;
        e.a().getClass();
        if (!isParsed()) {
            parseDetails();
        }
        removeTag(str);
        a aVar = new a(str);
        b bVar = new b();
        bVar.f53696a = 19;
        bVar.f53698c = j10;
        aVar.f53695c.addElement(bVar);
        this.tags.addElement(aVar);
    }

    public void setTagValues(String str, String[] strArr) {
        Hashtable hashtable = tm.a.f55272b;
        e.a().getClass();
        if (!isParsed()) {
            parseDetails();
        }
        removeTag(str);
        a aVar = new a(str);
        for (String str2 : strArr) {
            b bVar = new b();
            bVar.f53696a = 8;
            bVar.f53697b = str2;
            aVar.f53695c.addElement(bVar);
        }
        this.tags.addElement(aVar);
    }

    public String toString() {
        C2959j b7 = tm.a.b(ajc$tjp_0, this, this);
        e.a().getClass();
        e.b(b7);
        if (!isParsed()) {
            parseDetails();
        }
        StringBuffer stringBuffer = new StringBuffer("XtraBox[");
        Iterator<a> it = this.tags.iterator();
        while (it.hasNext()) {
            a next = it.next();
            Iterator it2 = next.f53695c.iterator();
            while (it2.hasNext()) {
                b bVar = (b) it2.next();
                stringBuffer.append(next.f53694b);
                stringBuffer.append(ContainerUtils.KEY_VALUE_DELIMITER);
                stringBuffer.append(bVar.toString());
                stringBuffer.append(";");
            }
        }
        stringBuffer.append("]");
        return stringBuffer.toString();
    }

    public XtraBox(String str) {
        super(str);
        this.tags = new Vector<>();
        this.successfulParse = false;
    }

    public void setTagValue(String str, String str2) {
        Hashtable hashtable = tm.a.f55272b;
        e.a().getClass();
        if (!isParsed()) {
            parseDetails();
        }
        setTagValues(str, new String[]{str2});
    }

    public void setTagValue(String str, Date date) {
        Hashtable hashtable = tm.a.f55272b;
        e.a().getClass();
        if (!isParsed()) {
            parseDetails();
        }
        removeTag(str);
        a aVar = new a(str);
        b bVar = new b();
        bVar.f53696a = 21;
        bVar.f53700e = date;
        aVar.f53695c.addElement(bVar);
        this.tags.addElement(aVar);
    }
}
