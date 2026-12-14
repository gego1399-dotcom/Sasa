package io.sentry.protocol;

import io.sentry.ILogger;
import io.sentry.ObjectWriter;
import io.sentry.P;
import java.io.IOException;
import java.util.Map;
import org.mp4parser.boxes.UserBox;

/* loaded from: classes.dex */
public final class DebugImage implements P {
    public static final String JVM = "jvm";
    public static final String PROGUARD = "proguard";
    private String arch;
    private String codeFile;
    private String codeId;
    private String debugFile;
    private String debugId;
    private String imageAddr;
    private Long imageSize;
    private String type;
    private Map<String, Object> unknown;
    private String uuid;

    public String getArch() {
        return this.arch;
    }

    public String getCodeFile() {
        return this.codeFile;
    }

    public String getCodeId() {
        return this.codeId;
    }

    public String getDebugFile() {
        return this.debugFile;
    }

    public String getDebugId() {
        return this.debugId;
    }

    public String getImageAddr() {
        return this.imageAddr;
    }

    public Long getImageSize() {
        return this.imageSize;
    }

    public String getType() {
        return this.type;
    }

    public Map<String, Object> getUnknown() {
        return this.unknown;
    }

    public String getUuid() {
        return this.uuid;
    }

    @Override // io.sentry.P
    public void serialize(ObjectWriter objectWriter, ILogger iLogger) throws IOException {
        objectWriter.D();
        if (this.uuid != null) {
            objectWriter.q(UserBox.TYPE).u(this.uuid);
        }
        if (this.type != null) {
            objectWriter.q("type").u(this.type);
        }
        if (this.debugId != null) {
            objectWriter.q("debug_id").u(this.debugId);
        }
        if (this.debugFile != null) {
            objectWriter.q("debug_file").u(this.debugFile);
        }
        if (this.codeId != null) {
            objectWriter.q("code_id").u(this.codeId);
        }
        if (this.codeFile != null) {
            objectWriter.q("code_file").u(this.codeFile);
        }
        if (this.imageAddr != null) {
            objectWriter.q("image_addr").u(this.imageAddr);
        }
        if (this.imageSize != null) {
            objectWriter.q("image_size").C(this.imageSize);
        }
        if (this.arch != null) {
            objectWriter.q("arch").u(this.arch);
        }
        Map<String, Object> map = this.unknown;
        if (map != null) {
            for (String str : map.keySet()) {
                objectWriter.q(str).I(iLogger, this.unknown.get(str));
            }
        }
        objectWriter.F();
    }

    public void setArch(String str) {
        this.arch = str;
    }

    public void setCodeFile(String str) {
        this.codeFile = str;
    }

    public void setCodeId(String str) {
        this.codeId = str;
    }

    public void setDebugFile(String str) {
        this.debugFile = str;
    }

    public void setDebugId(String str) {
        this.debugId = str;
    }

    public void setImageAddr(String str) {
        this.imageAddr = str;
    }

    public void setImageSize(Long l10) {
        this.imageSize = l10;
    }

    public void setType(String str) {
        this.type = str;
    }

    public void setUnknown(Map<String, Object> map) {
        this.unknown = map;
    }

    public void setUuid(String str) {
        this.uuid = str;
    }

    public void setImageSize(long j10) {
        this.imageSize = Long.valueOf(j10);
    }
}
