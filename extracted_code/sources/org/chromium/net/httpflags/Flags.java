package org.chromium.net.httpflags;

import com.google.protobuf.AbstractC2663k;
import com.google.protobuf.AbstractC2671o;
import com.google.protobuf.C2656g0;
import com.google.protobuf.C2658h0;
import com.google.protobuf.C2688x;
import com.google.protobuf.E;
import com.google.protobuf.F;
import com.google.protobuf.I;
import com.google.protobuf.InterfaceC2681t0;
import com.google.protobuf.J;
import com.google.protobuf.V0;
import com.google.protobuf.W;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.util.Collections;
import java.util.Map;

/* loaded from: classes.dex */
public final class Flags extends J implements FlagsOrBuilder {
    private static final Flags DEFAULT_INSTANCE;
    public static final int FLAGS_FIELD_NUMBER = 1;
    private static volatile InterfaceC2681t0 PARSER;
    private C2658h0 flags_ = C2658h0.f33458b;

    /* renamed from: org.chromium.net.httpflags.Flags$1, reason: invalid class name */
    public static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] $SwitchMap$com$google$protobuf$GeneratedMessageLite$MethodToInvoke;

        static {
            int[] iArr = new int[I.values().length];
            $SwitchMap$com$google$protobuf$GeneratedMessageLite$MethodToInvoke = iArr;
            try {
                iArr[3] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                $SwitchMap$com$google$protobuf$GeneratedMessageLite$MethodToInvoke[4] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                $SwitchMap$com$google$protobuf$GeneratedMessageLite$MethodToInvoke[2] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                $SwitchMap$com$google$protobuf$GeneratedMessageLite$MethodToInvoke[5] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                $SwitchMap$com$google$protobuf$GeneratedMessageLite$MethodToInvoke[6] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                $SwitchMap$com$google$protobuf$GeneratedMessageLite$MethodToInvoke[0] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                $SwitchMap$com$google$protobuf$GeneratedMessageLite$MethodToInvoke[1] = 7;
            } catch (NoSuchFieldError unused7) {
            }
        }
    }

    public static final class Builder extends E implements FlagsOrBuilder {
        public /* synthetic */ Builder(int i10) {
            this();
        }

        public Builder clearFlags() {
            copyOnWrite();
            ((Flags) this.instance).getMutableFlagsMap().clear();
            return this;
        }

        @Override // org.chromium.net.httpflags.FlagsOrBuilder
        public boolean containsFlags(String str) {
            str.getClass();
            return ((Flags) this.instance).getFlagsMap().containsKey(str);
        }

        @Override // org.chromium.net.httpflags.FlagsOrBuilder
        @Deprecated
        public Map<String, FlagValue> getFlags() {
            return getFlagsMap();
        }

        @Override // org.chromium.net.httpflags.FlagsOrBuilder
        public int getFlagsCount() {
            return ((Flags) this.instance).getFlagsMap().size();
        }

        @Override // org.chromium.net.httpflags.FlagsOrBuilder
        public Map<String, FlagValue> getFlagsMap() {
            return Collections.unmodifiableMap(((Flags) this.instance).getFlagsMap());
        }

        @Override // org.chromium.net.httpflags.FlagsOrBuilder
        public FlagValue getFlagsOrDefault(String str, FlagValue flagValue) {
            str.getClass();
            Map<String, FlagValue> flagsMap = ((Flags) this.instance).getFlagsMap();
            return flagsMap.containsKey(str) ? flagsMap.get(str) : flagValue;
        }

        @Override // org.chromium.net.httpflags.FlagsOrBuilder
        public FlagValue getFlagsOrThrow(String str) {
            str.getClass();
            Map<String, FlagValue> flagsMap = ((Flags) this.instance).getFlagsMap();
            if (flagsMap.containsKey(str)) {
                return flagsMap.get(str);
            }
            throw new IllegalArgumentException();
        }

        public Builder putAllFlags(Map<String, FlagValue> map) {
            copyOnWrite();
            ((Flags) this.instance).getMutableFlagsMap().putAll(map);
            return this;
        }

        public Builder putFlags(String str, FlagValue flagValue) {
            str.getClass();
            flagValue.getClass();
            copyOnWrite();
            ((Flags) this.instance).getMutableFlagsMap().put(str, flagValue);
            return this;
        }

        public Builder removeFlags(String str) {
            str.getClass();
            copyOnWrite();
            ((Flags) this.instance).getMutableFlagsMap().remove(str);
            return this;
        }

        private Builder() {
            super(Flags.DEFAULT_INSTANCE);
        }
    }

    public static final class FlagsDefaultEntryHolder {
        static final C2656g0 defaultEntry = new C2656g0(V0.f33408c, V0.f33410e, FlagValue.getDefaultInstance());

        private FlagsDefaultEntryHolder() {
        }
    }

    static {
        Flags flags = new Flags();
        DEFAULT_INSTANCE = flags;
        J.registerDefaultInstance(Flags.class, flags);
    }

    private Flags() {
    }

    public static Flags getDefaultInstance() {
        return DEFAULT_INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public Map<String, FlagValue> getMutableFlagsMap() {
        return internalGetMutableFlags();
    }

    private C2658h0 internalGetFlags() {
        return this.flags_;
    }

    private C2658h0 internalGetMutableFlags() {
        C2658h0 c2658h0 = this.flags_;
        if (!c2658h0.f33459a) {
            this.flags_ = c2658h0.c();
        }
        return this.flags_;
    }

    public static Builder newBuilder() {
        return (Builder) DEFAULT_INSTANCE.createBuilder();
    }

    public static Flags parseDelimitedFrom(InputStream inputStream) throws IOException {
        return (Flags) J.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream);
    }

    public static Flags parseFrom(ByteBuffer byteBuffer) throws W {
        return (Flags) J.parseFrom(DEFAULT_INSTANCE, byteBuffer);
    }

    public static InterfaceC2681t0 parser() {
        return DEFAULT_INSTANCE.getParserForType();
    }

    @Override // org.chromium.net.httpflags.FlagsOrBuilder
    public boolean containsFlags(String str) {
        str.getClass();
        return internalGetFlags().containsKey(str);
    }

    @Override // com.google.protobuf.J
    public final Object dynamicMethod(I i10, Object obj, Object obj2) {
        InterfaceC2681t0 interfaceC2681t0;
        switch (i10.ordinal()) {
            case 0:
                return (byte) 1;
            case 1:
                return null;
            case 2:
                return J.newMessageInfo(DEFAULT_INSTANCE, "\u0001\u0001\u0000\u0000\u0001\u0001\u0001\u0001\u0000\u0000\u00012", new Object[]{"flags_", FlagsDefaultEntryHolder.defaultEntry});
            case 3:
                return new Flags();
            case 4:
                return new Builder(0);
            case 5:
                return DEFAULT_INSTANCE;
            case 6:
                InterfaceC2681t0 interfaceC2681t02 = PARSER;
                if (interfaceC2681t02 != null) {
                    return interfaceC2681t02;
                }
                synchronized (Flags.class) {
                    try {
                        interfaceC2681t0 = PARSER;
                        if (interfaceC2681t0 == null) {
                            interfaceC2681t0 = new F();
                            PARSER = interfaceC2681t0;
                        }
                    } catch (Throwable th2) {
                        throw th2;
                    }
                }
                return interfaceC2681t0;
            default:
                throw new UnsupportedOperationException();
        }
    }

    @Override // org.chromium.net.httpflags.FlagsOrBuilder
    @Deprecated
    public Map<String, FlagValue> getFlags() {
        return getFlagsMap();
    }

    @Override // org.chromium.net.httpflags.FlagsOrBuilder
    public int getFlagsCount() {
        return internalGetFlags().size();
    }

    @Override // org.chromium.net.httpflags.FlagsOrBuilder
    public Map<String, FlagValue> getFlagsMap() {
        return Collections.unmodifiableMap(internalGetFlags());
    }

    @Override // org.chromium.net.httpflags.FlagsOrBuilder
    public FlagValue getFlagsOrDefault(String str, FlagValue flagValue) {
        str.getClass();
        C2658h0 internalGetFlags = internalGetFlags();
        return internalGetFlags.containsKey(str) ? (FlagValue) internalGetFlags.get(str) : flagValue;
    }

    @Override // org.chromium.net.httpflags.FlagsOrBuilder
    public FlagValue getFlagsOrThrow(String str) {
        str.getClass();
        C2658h0 internalGetFlags = internalGetFlags();
        if (internalGetFlags.containsKey(str)) {
            return (FlagValue) internalGetFlags.get(str);
        }
        throw new IllegalArgumentException();
    }

    public static Builder newBuilder(Flags flags) {
        return (Builder) DEFAULT_INSTANCE.createBuilder(flags);
    }

    public static Flags parseDelimitedFrom(InputStream inputStream, C2688x c2688x) throws IOException {
        return (Flags) J.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream, c2688x);
    }

    public static Flags parseFrom(ByteBuffer byteBuffer, C2688x c2688x) throws W {
        return (Flags) J.parseFrom(DEFAULT_INSTANCE, byteBuffer, c2688x);
    }

    public static Flags parseFrom(AbstractC2663k abstractC2663k) throws W {
        return (Flags) J.parseFrom(DEFAULT_INSTANCE, abstractC2663k);
    }

    public static Flags parseFrom(AbstractC2663k abstractC2663k, C2688x c2688x) throws W {
        return (Flags) J.parseFrom(DEFAULT_INSTANCE, abstractC2663k, c2688x);
    }

    public static Flags parseFrom(byte[] bArr) throws W {
        return (Flags) J.parseFrom(DEFAULT_INSTANCE, bArr);
    }

    public static Flags parseFrom(byte[] bArr, C2688x c2688x) throws W {
        return (Flags) J.parseFrom(DEFAULT_INSTANCE, bArr, c2688x);
    }

    public static Flags parseFrom(InputStream inputStream) throws IOException {
        return (Flags) J.parseFrom(DEFAULT_INSTANCE, inputStream);
    }

    public static Flags parseFrom(InputStream inputStream, C2688x c2688x) throws IOException {
        return (Flags) J.parseFrom(DEFAULT_INSTANCE, inputStream, c2688x);
    }

    public static Flags parseFrom(AbstractC2671o abstractC2671o) throws IOException {
        return (Flags) J.parseFrom(DEFAULT_INSTANCE, abstractC2671o);
    }

    public static Flags parseFrom(AbstractC2671o abstractC2671o, C2688x c2688x) throws IOException {
        return (Flags) J.parseFrom(DEFAULT_INSTANCE, abstractC2671o, c2688x);
    }
}
