package org.chromium.net.impl.proto;

import com.google.protobuf.AbstractC2663k;
import com.google.protobuf.AbstractC2671o;
import com.google.protobuf.C2688x;
import com.google.protobuf.E;
import com.google.protobuf.F;
import com.google.protobuf.I;
import com.google.protobuf.InterfaceC2681t0;
import com.google.protobuf.J;
import com.google.protobuf.W;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;

/* loaded from: classes4.dex */
public final class Proxy extends J implements ProxyOrBuilder {
    private static final Proxy DEFAULT_INSTANCE;
    public static final int HOST_FIELD_NUMBER = 2;
    private static volatile InterfaceC2681t0 PARSER = null;
    public static final int PORT_FIELD_NUMBER = 3;
    public static final int SCHEME_FIELD_NUMBER = 1;
    private int bitField0_;
    private String host_ = "";
    private int port_;
    private int scheme_;

    /* renamed from: org.chromium.net.impl.proto.Proxy$1, reason: invalid class name */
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

    public static final class Builder extends E implements ProxyOrBuilder {
        public /* synthetic */ Builder(int i10) {
            this();
        }

        public Builder clearHost() {
            copyOnWrite();
            ((Proxy) this.instance).clearHost();
            return this;
        }

        public Builder clearPort() {
            copyOnWrite();
            ((Proxy) this.instance).clearPort();
            return this;
        }

        public Builder clearScheme() {
            copyOnWrite();
            ((Proxy) this.instance).clearScheme();
            return this;
        }

        @Override // org.chromium.net.impl.proto.ProxyOrBuilder
        public String getHost() {
            return ((Proxy) this.instance).getHost();
        }

        @Override // org.chromium.net.impl.proto.ProxyOrBuilder
        public AbstractC2663k getHostBytes() {
            return ((Proxy) this.instance).getHostBytes();
        }

        @Override // org.chromium.net.impl.proto.ProxyOrBuilder
        public int getPort() {
            return ((Proxy) this.instance).getPort();
        }

        @Override // org.chromium.net.impl.proto.ProxyOrBuilder
        public ProxyScheme getScheme() {
            return ((Proxy) this.instance).getScheme();
        }

        @Override // org.chromium.net.impl.proto.ProxyOrBuilder
        public boolean hasHost() {
            return ((Proxy) this.instance).hasHost();
        }

        @Override // org.chromium.net.impl.proto.ProxyOrBuilder
        public boolean hasPort() {
            return ((Proxy) this.instance).hasPort();
        }

        @Override // org.chromium.net.impl.proto.ProxyOrBuilder
        public boolean hasScheme() {
            return ((Proxy) this.instance).hasScheme();
        }

        public Builder setHost(String str) {
            copyOnWrite();
            ((Proxy) this.instance).setHost(str);
            return this;
        }

        public Builder setHostBytes(AbstractC2663k abstractC2663k) {
            copyOnWrite();
            ((Proxy) this.instance).setHostBytes(abstractC2663k);
            return this;
        }

        public Builder setPort(int i10) {
            copyOnWrite();
            ((Proxy) this.instance).setPort(i10);
            return this;
        }

        public Builder setScheme(ProxyScheme proxyScheme) {
            copyOnWrite();
            ((Proxy) this.instance).setScheme(proxyScheme);
            return this;
        }

        private Builder() {
            super(Proxy.DEFAULT_INSTANCE);
        }
    }

    static {
        Proxy proxy = new Proxy();
        DEFAULT_INSTANCE = proxy;
        J.registerDefaultInstance(Proxy.class, proxy);
    }

    private Proxy() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearHost() {
        this.bitField0_ &= -3;
        this.host_ = getDefaultInstance().getHost();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearPort() {
        this.bitField0_ &= -5;
        this.port_ = 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearScheme() {
        this.bitField0_ &= -2;
        this.scheme_ = 0;
    }

    public static Proxy getDefaultInstance() {
        return DEFAULT_INSTANCE;
    }

    public static Builder newBuilder() {
        return (Builder) DEFAULT_INSTANCE.createBuilder();
    }

    public static Proxy parseDelimitedFrom(InputStream inputStream) throws IOException {
        return (Proxy) J.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream);
    }

    public static Proxy parseFrom(ByteBuffer byteBuffer) throws W {
        return (Proxy) J.parseFrom(DEFAULT_INSTANCE, byteBuffer);
    }

    public static InterfaceC2681t0 parser() {
        return DEFAULT_INSTANCE.getParserForType();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setHost(String str) {
        str.getClass();
        this.bitField0_ |= 2;
        this.host_ = str;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setHostBytes(AbstractC2663k abstractC2663k) {
        this.host_ = abstractC2663k.B();
        this.bitField0_ |= 2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setPort(int i10) {
        this.bitField0_ |= 4;
        this.port_ = i10;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setScheme(ProxyScheme proxyScheme) {
        this.scheme_ = proxyScheme.getNumber();
        this.bitField0_ |= 1;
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
                return J.newMessageInfo(DEFAULT_INSTANCE, "\u0001\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0000\u0000\u0001᠌\u0000\u0002ဈ\u0001\u0003င\u0002", new Object[]{"bitField0_", "scheme_", ProxyScheme.internalGetVerifier(), "host_", "port_"});
            case 3:
                return new Proxy();
            case 4:
                return new Builder(0);
            case 5:
                return DEFAULT_INSTANCE;
            case 6:
                InterfaceC2681t0 interfaceC2681t02 = PARSER;
                if (interfaceC2681t02 != null) {
                    return interfaceC2681t02;
                }
                synchronized (Proxy.class) {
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

    @Override // org.chromium.net.impl.proto.ProxyOrBuilder
    public String getHost() {
        return this.host_;
    }

    @Override // org.chromium.net.impl.proto.ProxyOrBuilder
    public AbstractC2663k getHostBytes() {
        return AbstractC2663k.s(this.host_);
    }

    @Override // org.chromium.net.impl.proto.ProxyOrBuilder
    public int getPort() {
        return this.port_;
    }

    @Override // org.chromium.net.impl.proto.ProxyOrBuilder
    public ProxyScheme getScheme() {
        ProxyScheme forNumber = ProxyScheme.forNumber(this.scheme_);
        return forNumber == null ? ProxyScheme.DIRECT : forNumber;
    }

    @Override // org.chromium.net.impl.proto.ProxyOrBuilder
    public boolean hasHost() {
        return (this.bitField0_ & 2) != 0;
    }

    @Override // org.chromium.net.impl.proto.ProxyOrBuilder
    public boolean hasPort() {
        return (this.bitField0_ & 4) != 0;
    }

    @Override // org.chromium.net.impl.proto.ProxyOrBuilder
    public boolean hasScheme() {
        return (this.bitField0_ & 1) != 0;
    }

    public static Builder newBuilder(Proxy proxy) {
        return (Builder) DEFAULT_INSTANCE.createBuilder(proxy);
    }

    public static Proxy parseDelimitedFrom(InputStream inputStream, C2688x c2688x) throws IOException {
        return (Proxy) J.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream, c2688x);
    }

    public static Proxy parseFrom(ByteBuffer byteBuffer, C2688x c2688x) throws W {
        return (Proxy) J.parseFrom(DEFAULT_INSTANCE, byteBuffer, c2688x);
    }

    public static Proxy parseFrom(AbstractC2663k abstractC2663k) throws W {
        return (Proxy) J.parseFrom(DEFAULT_INSTANCE, abstractC2663k);
    }

    public static Proxy parseFrom(AbstractC2663k abstractC2663k, C2688x c2688x) throws W {
        return (Proxy) J.parseFrom(DEFAULT_INSTANCE, abstractC2663k, c2688x);
    }

    public static Proxy parseFrom(byte[] bArr) throws W {
        return (Proxy) J.parseFrom(DEFAULT_INSTANCE, bArr);
    }

    public static Proxy parseFrom(byte[] bArr, C2688x c2688x) throws W {
        return (Proxy) J.parseFrom(DEFAULT_INSTANCE, bArr, c2688x);
    }

    public static Proxy parseFrom(InputStream inputStream) throws IOException {
        return (Proxy) J.parseFrom(DEFAULT_INSTANCE, inputStream);
    }

    public static Proxy parseFrom(InputStream inputStream, C2688x c2688x) throws IOException {
        return (Proxy) J.parseFrom(DEFAULT_INSTANCE, inputStream, c2688x);
    }

    public static Proxy parseFrom(AbstractC2671o abstractC2671o) throws IOException {
        return (Proxy) J.parseFrom(DEFAULT_INSTANCE, abstractC2671o);
    }

    public static Proxy parseFrom(AbstractC2671o abstractC2671o, C2688x c2688x) throws IOException {
        return (Proxy) J.parseFrom(DEFAULT_INSTANCE, abstractC2671o, c2688x);
    }
}
