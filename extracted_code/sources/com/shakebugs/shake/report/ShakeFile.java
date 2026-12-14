package com.shakebugs.shake.report;

import java.io.File;
import java.io.Serializable;
import kotlin.Metadata;
import kotlin.io.FilesKt;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\t\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u0017\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006B\u0017\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\u0003¢\u0006\u0002\u0010\bB\u000f\b\u0016\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\tB\u000f\b\u0016\u0012\u0006\u0010\u0007\u001a\u00020\u0003¢\u0006\u0002\u0010\nJ\u0006\u0010\u0010\u001a\u00020\u0011J\u0006\u0010\u0012\u001a\u00020\u0013R\u001a\u0010\u0004\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\tR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u0014"}, d2 = {"Lcom/shakebugs/shake/report/ShakeFile;", "Ljava/io/Serializable;", "name", "", "file", "Ljava/io/File;", "(Ljava/lang/String;Ljava/io/File;)V", "filePath", "(Ljava/lang/String;Ljava/lang/String;)V", "(Ljava/io/File;)V", "(Ljava/lang/String;)V", "getFile", "()Ljava/io/File;", "setFile", "getName", "()Ljava/lang/String;", "exists", "", "size", "", "shake_productionRelease"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: classes4.dex */
public final class ShakeFile implements Serializable {
    private File file;
    private final String name;

    public ShakeFile(String name, File file) {
        Intrinsics.d(name, "name");
        Intrinsics.d(file, "file");
        this.name = name;
        this.file = file;
    }

    public final boolean exists() {
        return this.file.exists() && !this.file.isDirectory();
    }

    public final File getFile() {
        return this.file;
    }

    public final String getName() {
        return this.name;
    }

    public final void setFile(File file) {
        Intrinsics.d(file, "<set-?>");
        this.file = file;
    }

    public final long size() {
        return this.file.length();
    }

    public ShakeFile(String name, String filePath) {
        Intrinsics.d(name, "name");
        Intrinsics.d(filePath, "filePath");
        this.name = name;
        this.file = new File(filePath);
    }

    public ShakeFile(File file) {
        Intrinsics.d(file, "file");
        this.file = file;
        this.name = FilesKt.b0(file);
    }

    public ShakeFile(String filePath) {
        Intrinsics.d(filePath, "filePath");
        File file = new File(filePath);
        this.file = file;
        this.name = FilesKt.b0(file);
    }
}
