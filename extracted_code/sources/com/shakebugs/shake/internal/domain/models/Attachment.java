package com.shakebugs.shake.internal.domain.models;

import Rh.C;
import com.shakebugs.shake.internal.view.CanvasElement;
import io.sentry.protocol.User;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.p;

@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b \n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0005\b\u0086\b\u0018\u00002\u00020\u0001Bu\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0003\u0012\u0018\b\u0002\u0010\b\u001a\u0012\u0012\u0004\u0012\u00020\n0\tj\b\u0012\u0004\u0012\u00020\n`\u000b\u0012\u0018\b\u0002\u0010\f\u001a\u0012\u0012\u0004\u0012\u00020\n0\tj\b\u0012\u0004\u0012\u00020\n`\u000b\u0012\b\b\u0002\u0010\r\u001a\u00020\u0003¢\u0006\u0002\u0010\u000eJ\t\u0010\"\u001a\u00020\u0003HÆ\u0003J\t\u0010#\u001a\u00020\u0003HÆ\u0003J\t\u0010$\u001a\u00020\u0003HÆ\u0003J\t\u0010%\u001a\u00020\u0003HÆ\u0003J\t\u0010&\u001a\u00020\u0003HÆ\u0003J\u0019\u0010'\u001a\u0012\u0012\u0004\u0012\u00020\n0\tj\b\u0012\u0004\u0012\u00020\n`\u000bHÆ\u0003J\u0019\u0010(\u001a\u0012\u0012\u0004\u0012\u00020\n0\tj\b\u0012\u0004\u0012\u00020\n`\u000bHÆ\u0003J\t\u0010)\u001a\u00020\u0003HÆ\u0003Jy\u0010*\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\u00032\u0018\b\u0002\u0010\b\u001a\u0012\u0012\u0004\u0012\u00020\n0\tj\b\u0012\u0004\u0012\u00020\n`\u000b2\u0018\b\u0002\u0010\f\u001a\u0012\u0012\u0004\u0012\u00020\n0\tj\b\u0012\u0004\u0012\u00020\n`\u000b2\b\b\u0002\u0010\r\u001a\u00020\u0003HÆ\u0001J\u0013\u0010+\u001a\u00020,2\b\u0010-\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010.\u001a\u00020/HÖ\u0001J\u0006\u00100\u001a\u00020,J\u0006\u00101\u001a\u00020,J\u0006\u00102\u001a\u00020,J\t\u00103\u001a\u00020\u0003HÖ\u0001R*\u0010\f\u001a\u0012\u0012\u0004\u0012\u00020\n0\tj\b\u0012\u0004\u0012\u00020\n`\u000bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000f\u0010\u0010\"\u0004\b\u0011\u0010\u0012R*\u0010\b\u001a\u0012\u0012\u0004\u0012\u00020\n0\tj\b\u0012\u0004\u0012\u00020\n`\u000bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0013\u0010\u0010\"\u0004\b\u0014\u0010\u0012R\u001a\u0010\u0004\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0015\u0010\u0016\"\u0004\b\u0017\u0010\u0018R\u001a\u0010\u0006\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0019\u0010\u0016\"\u0004\b\u001a\u0010\u0018R\u001a\u0010\u0005\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001b\u0010\u0016\"\u0004\b\u001c\u0010\u0018R\u0011\u0010\r\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u0016R\u001a\u0010\u0007\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001e\u0010\u0016\"\u0004\b\u001f\u0010\u0018R\u001a\u0010\u0002\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b \u0010\u0016\"\u0004\b!\u0010\u0018¨\u00064"}, d2 = {"Lcom/shakebugs/shake/internal/domain/models/Attachment;", "", "originalFile", "", "editingFile", "fileName", "fileExt", "mimeType", "drawings", "Ljava/util/ArrayList;", "Lcom/shakebugs/shake/internal/view/CanvasElement;", "Lkotlin/collections/ArrayList;", "blurs", User.JsonKeys.ID, "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/ArrayList;Ljava/util/ArrayList;Ljava/lang/String;)V", "getBlurs", "()Ljava/util/ArrayList;", "setBlurs", "(Ljava/util/ArrayList;)V", "getDrawings", "setDrawings", "getEditingFile", "()Ljava/lang/String;", "setEditingFile", "(Ljava/lang/String;)V", "getFileExt", "setFileExt", "getFileName", "setFileName", "getId", "getMimeType", "setMimeType", "getOriginalFile", "setOriginalFile", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "copy", "equals", "", "other", "hashCode", "", "isImage", "isOther", "isVideo", "toString", "shake_productionRelease"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: classes4.dex */
public final /* data */ class Attachment {
    private ArrayList<CanvasElement> blurs;
    private ArrayList<CanvasElement> drawings;
    private String editingFile;
    private String fileExt;
    private String fileName;
    private final String id;
    private String mimeType;
    private String originalFile;

    public Attachment() {
        this(null, null, null, null, null, null, null, null, 255, null);
    }

    public static /* synthetic */ Attachment copy$default(Attachment attachment, String str, String str2, String str3, String str4, String str5, ArrayList arrayList, ArrayList arrayList2, String str6, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = attachment.originalFile;
        }
        if ((i10 & 2) != 0) {
            str2 = attachment.editingFile;
        }
        if ((i10 & 4) != 0) {
            str3 = attachment.fileName;
        }
        if ((i10 & 8) != 0) {
            str4 = attachment.fileExt;
        }
        if ((i10 & 16) != 0) {
            str5 = attachment.mimeType;
        }
        if ((i10 & 32) != 0) {
            arrayList = attachment.drawings;
        }
        if ((i10 & 64) != 0) {
            arrayList2 = attachment.blurs;
        }
        if ((i10 & 128) != 0) {
            str6 = attachment.id;
        }
        ArrayList arrayList3 = arrayList2;
        String str7 = str6;
        String str8 = str5;
        ArrayList arrayList4 = arrayList;
        return attachment.copy(str, str2, str3, str4, str8, arrayList4, arrayList3, str7);
    }

    /* renamed from: component1, reason: from getter */
    public final String getOriginalFile() {
        return this.originalFile;
    }

    /* renamed from: component2, reason: from getter */
    public final String getEditingFile() {
        return this.editingFile;
    }

    /* renamed from: component3, reason: from getter */
    public final String getFileName() {
        return this.fileName;
    }

    /* renamed from: component4, reason: from getter */
    public final String getFileExt() {
        return this.fileExt;
    }

    /* renamed from: component5, reason: from getter */
    public final String getMimeType() {
        return this.mimeType;
    }

    public final ArrayList<CanvasElement> component6() {
        return this.drawings;
    }

    public final ArrayList<CanvasElement> component7() {
        return this.blurs;
    }

    /* renamed from: component8, reason: from getter */
    public final String getId() {
        return this.id;
    }

    public final Attachment copy(String originalFile, String editingFile, String fileName, String fileExt, String mimeType, ArrayList<CanvasElement> drawings, ArrayList<CanvasElement> blurs, String id2) {
        Intrinsics.d(originalFile, "originalFile");
        Intrinsics.d(editingFile, "editingFile");
        Intrinsics.d(fileName, "fileName");
        Intrinsics.d(fileExt, "fileExt");
        Intrinsics.d(mimeType, "mimeType");
        Intrinsics.d(drawings, "drawings");
        Intrinsics.d(blurs, "blurs");
        Intrinsics.d(id2, "id");
        return new Attachment(originalFile, editingFile, fileName, fileExt, mimeType, drawings, blurs, id2);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof Attachment)) {
            return false;
        }
        Attachment attachment = (Attachment) other;
        return Intrinsics.areEqual(this.originalFile, attachment.originalFile) && Intrinsics.areEqual(this.editingFile, attachment.editingFile) && Intrinsics.areEqual(this.fileName, attachment.fileName) && Intrinsics.areEqual(this.fileExt, attachment.fileExt) && Intrinsics.areEqual(this.mimeType, attachment.mimeType) && Intrinsics.areEqual(this.drawings, attachment.drawings) && Intrinsics.areEqual(this.blurs, attachment.blurs) && Intrinsics.areEqual(this.id, attachment.id);
    }

    public final ArrayList<CanvasElement> getBlurs() {
        return this.blurs;
    }

    public final ArrayList<CanvasElement> getDrawings() {
        return this.drawings;
    }

    public final String getEditingFile() {
        return this.editingFile;
    }

    public final String getFileExt() {
        return this.fileExt;
    }

    public final String getFileName() {
        return this.fileName;
    }

    public final String getId() {
        return this.id;
    }

    public final String getMimeType() {
        return this.mimeType;
    }

    public final String getOriginalFile() {
        return this.originalFile;
    }

    public int hashCode() {
        return this.id.hashCode() + ((this.blurs.hashCode() + ((this.drawings.hashCode() + C.e(C.e(C.e(C.e(this.originalFile.hashCode() * 31, 31, this.editingFile), 31, this.fileName), 31, this.fileExt), 31, this.mimeType)) * 31)) * 31);
    }

    public final boolean isImage() {
        return p.m1(this.mimeType, "image", false);
    }

    public final boolean isOther() {
        return (isVideo() || isImage()) ? false : true;
    }

    public final boolean isVideo() {
        return p.m1(this.mimeType, "video", false);
    }

    public final void setBlurs(ArrayList<CanvasElement> arrayList) {
        Intrinsics.d(arrayList, "<set-?>");
        this.blurs = arrayList;
    }

    public final void setDrawings(ArrayList<CanvasElement> arrayList) {
        Intrinsics.d(arrayList, "<set-?>");
        this.drawings = arrayList;
    }

    public final void setEditingFile(String str) {
        Intrinsics.d(str, "<set-?>");
        this.editingFile = str;
    }

    public final void setFileExt(String str) {
        Intrinsics.d(str, "<set-?>");
        this.fileExt = str;
    }

    public final void setFileName(String str) {
        Intrinsics.d(str, "<set-?>");
        this.fileName = str;
    }

    public final void setMimeType(String str) {
        Intrinsics.d(str, "<set-?>");
        this.mimeType = str;
    }

    public final void setOriginalFile(String str) {
        Intrinsics.d(str, "<set-?>");
        this.originalFile = str;
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder("Attachment(originalFile=");
        sb2.append(this.originalFile);
        sb2.append(", editingFile=");
        sb2.append(this.editingFile);
        sb2.append(", fileName=");
        sb2.append(this.fileName);
        sb2.append(", fileExt=");
        sb2.append(this.fileExt);
        sb2.append(", mimeType=");
        sb2.append(this.mimeType);
        sb2.append(", drawings=");
        sb2.append(this.drawings);
        sb2.append(", blurs=");
        sb2.append(this.blurs);
        sb2.append(", id=");
        return C.s(sb2, this.id, ')');
    }

    public Attachment(String originalFile, String editingFile, String fileName, String fileExt, String mimeType, ArrayList<CanvasElement> drawings, ArrayList<CanvasElement> blurs, String id2) {
        Intrinsics.d(originalFile, "originalFile");
        Intrinsics.d(editingFile, "editingFile");
        Intrinsics.d(fileName, "fileName");
        Intrinsics.d(fileExt, "fileExt");
        Intrinsics.d(mimeType, "mimeType");
        Intrinsics.d(drawings, "drawings");
        Intrinsics.d(blurs, "blurs");
        Intrinsics.d(id2, "id");
        this.originalFile = originalFile;
        this.editingFile = editingFile;
        this.fileName = fileName;
        this.fileExt = fileExt;
        this.mimeType = mimeType;
        this.drawings = drawings;
        this.blurs = blurs;
        this.id = id2;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public /* synthetic */ Attachment(java.lang.String r2, java.lang.String r3, java.lang.String r4, java.lang.String r5, java.lang.String r6, java.util.ArrayList r7, java.util.ArrayList r8, java.lang.String r9, int r10, kotlin.jvm.internal.DefaultConstructorMarker r11) {
        /*
            r1 = this;
            r11 = r10 & 1
            java.lang.String r0 = ""
            if (r11 == 0) goto L7
            r2 = r0
        L7:
            r11 = r10 & 2
            if (r11 == 0) goto Lc
            r3 = r0
        Lc:
            r11 = r10 & 4
            if (r11 == 0) goto L11
            r4 = r0
        L11:
            r11 = r10 & 8
            if (r11 == 0) goto L16
            r5 = r0
        L16:
            r11 = r10 & 16
            if (r11 == 0) goto L1b
            r6 = r0
        L1b:
            r11 = r10 & 32
            if (r11 == 0) goto L24
            java.util.ArrayList r7 = new java.util.ArrayList
            r7.<init>()
        L24:
            r11 = r10 & 64
            if (r11 == 0) goto L2d
            java.util.ArrayList r8 = new java.util.ArrayList
            r8.<init>()
        L2d:
            r10 = r10 & 128(0x80, float:1.794E-43)
            if (r10 == 0) goto L3e
            java.util.UUID r9 = java.util.UUID.randomUUID()
            java.lang.String r9 = r9.toString()
            java.lang.String r10 = "randomUUID().toString()"
            kotlin.jvm.internal.Intrinsics.c(r9, r10)
        L3e:
            r10 = r9
            r9 = r8
            r8 = r7
            r7 = r6
            r6 = r5
            r5 = r4
            r4 = r3
            r3 = r2
            r2 = r1
            r2.<init>(r3, r4, r5, r6, r7, r8, r9, r10)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.shakebugs.shake.internal.domain.models.Attachment.<init>(java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.util.ArrayList, java.util.ArrayList, java.lang.String, int, kotlin.jvm.internal.DefaultConstructorMarker):void");
    }
}
