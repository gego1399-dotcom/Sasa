package org.chromium.net.httpflags;

import com.google.protobuf.AbstractC2647c;
import com.google.protobuf.AbstractC2649d;
import com.google.protobuf.AbstractC2663k;
import com.google.protobuf.AbstractC2671o;
import com.google.protobuf.C2688x;
import com.google.protobuf.E;
import com.google.protobuf.F;
import com.google.protobuf.I;
import com.google.protobuf.InterfaceC2668m0;
import com.google.protobuf.InterfaceC2670n0;
import com.google.protobuf.InterfaceC2681t0;
import com.google.protobuf.J;
import com.google.protobuf.U;
import com.google.protobuf.W;
import com.huawei.hms.maps.model.BitmapDescriptorFactory;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.util.Collections;
import java.util.List;

/* loaded from: classes.dex */
public final class FlagValue extends J implements FlagValueOrBuilder {
    public static final int CONSTRAINED_VALUES_FIELD_NUMBER = 8;
    private static final FlagValue DEFAULT_INSTANCE;
    private static volatile InterfaceC2681t0 PARSER;
    private U constrainedValues_ = J.emptyProtobufList();

    /* renamed from: org.chromium.net.httpflags.FlagValue$1, reason: invalid class name */
    /* loaded from: classes4.dex */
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

    /* loaded from: classes4.dex */
    public static final class Builder extends E implements FlagValueOrBuilder {
        public /* synthetic */ Builder(int i10) {
            this();
        }

        public Builder addAllConstrainedValues(Iterable<? extends ConstrainedValue> iterable) {
            copyOnWrite();
            ((FlagValue) this.instance).addAllConstrainedValues(iterable);
            return this;
        }

        public Builder addConstrainedValues(ConstrainedValue constrainedValue) {
            copyOnWrite();
            ((FlagValue) this.instance).addConstrainedValues(constrainedValue);
            return this;
        }

        public Builder clearConstrainedValues() {
            copyOnWrite();
            ((FlagValue) this.instance).clearConstrainedValues();
            return this;
        }

        @Override // org.chromium.net.httpflags.FlagValueOrBuilder
        public ConstrainedValue getConstrainedValues(int i10) {
            return ((FlagValue) this.instance).getConstrainedValues(i10);
        }

        @Override // org.chromium.net.httpflags.FlagValueOrBuilder
        public int getConstrainedValuesCount() {
            return ((FlagValue) this.instance).getConstrainedValuesCount();
        }

        @Override // org.chromium.net.httpflags.FlagValueOrBuilder
        public List<ConstrainedValue> getConstrainedValuesList() {
            return Collections.unmodifiableList(((FlagValue) this.instance).getConstrainedValuesList());
        }

        public Builder removeConstrainedValues(int i10) {
            copyOnWrite();
            ((FlagValue) this.instance).removeConstrainedValues(i10);
            return this;
        }

        public Builder setConstrainedValues(int i10, ConstrainedValue constrainedValue) {
            copyOnWrite();
            ((FlagValue) this.instance).setConstrainedValues(i10, constrainedValue);
            return this;
        }

        private Builder() {
            super(FlagValue.DEFAULT_INSTANCE);
        }

        public Builder addConstrainedValues(int i10, ConstrainedValue constrainedValue) {
            copyOnWrite();
            ((FlagValue) this.instance).addConstrainedValues(i10, constrainedValue);
            return this;
        }

        public Builder setConstrainedValues(int i10, ConstrainedValue.Builder builder) {
            copyOnWrite();
            ((FlagValue) this.instance).setConstrainedValues(i10, (ConstrainedValue) builder.m22build());
            return this;
        }

        public Builder addConstrainedValues(ConstrainedValue.Builder builder) {
            copyOnWrite();
            ((FlagValue) this.instance).addConstrainedValues((ConstrainedValue) builder.m22build());
            return this;
        }

        public Builder addConstrainedValues(int i10, ConstrainedValue.Builder builder) {
            copyOnWrite();
            ((FlagValue) this.instance).addConstrainedValues(i10, (ConstrainedValue) builder.m22build());
            return this;
        }
    }

    /* loaded from: classes4.dex */
    public static final class ConstrainedValue extends J implements ConstrainedValueOrBuilder {
        public static final int APPLY_EVEN_IF_CRONET_TELEMETRY_DISABLED_FIELD_NUMBER = 8;
        public static final int APP_ID_FIELD_NUMBER = 1;
        public static final int BOOL_VALUE_FIELD_NUMBER = 3;
        public static final int BYTES_VALUE_FIELD_NUMBER = 7;
        private static final ConstrainedValue DEFAULT_INSTANCE;
        public static final int FLOAT_VALUE_FIELD_NUMBER = 5;
        public static final int INT_VALUE_FIELD_NUMBER = 4;
        public static final int MIN_VERSION_FIELD_NUMBER = 2;
        private static volatile InterfaceC2681t0 PARSER = null;
        public static final int STRING_VALUE_FIELD_NUMBER = 6;
        private boolean applyEvenIfCronetTelemetryDisabled_;
        private int bitField0_;
        private Object value_;
        private int valueCase_ = 0;
        private String appId_ = "";
        private String minVersion_ = "";

        public static final class Builder extends E implements ConstrainedValueOrBuilder {
            public /* synthetic */ Builder(int i10) {
                this();
            }

            public Builder clearAppId() {
                copyOnWrite();
                ((ConstrainedValue) this.instance).clearAppId();
                return this;
            }

            public Builder clearApplyEvenIfCronetTelemetryDisabled() {
                copyOnWrite();
                ((ConstrainedValue) this.instance).clearApplyEvenIfCronetTelemetryDisabled();
                return this;
            }

            public Builder clearBoolValue() {
                copyOnWrite();
                ((ConstrainedValue) this.instance).clearBoolValue();
                return this;
            }

            public Builder clearBytesValue() {
                copyOnWrite();
                ((ConstrainedValue) this.instance).clearBytesValue();
                return this;
            }

            public Builder clearFloatValue() {
                copyOnWrite();
                ((ConstrainedValue) this.instance).clearFloatValue();
                return this;
            }

            public Builder clearIntValue() {
                copyOnWrite();
                ((ConstrainedValue) this.instance).clearIntValue();
                return this;
            }

            public Builder clearMinVersion() {
                copyOnWrite();
                ((ConstrainedValue) this.instance).clearMinVersion();
                return this;
            }

            public Builder clearStringValue() {
                copyOnWrite();
                ((ConstrainedValue) this.instance).clearStringValue();
                return this;
            }

            public Builder clearValue() {
                copyOnWrite();
                ((ConstrainedValue) this.instance).clearValue();
                return this;
            }

            @Override // org.chromium.net.httpflags.FlagValue.ConstrainedValueOrBuilder
            public String getAppId() {
                return ((ConstrainedValue) this.instance).getAppId();
            }

            @Override // org.chromium.net.httpflags.FlagValue.ConstrainedValueOrBuilder
            public AbstractC2663k getAppIdBytes() {
                return ((ConstrainedValue) this.instance).getAppIdBytes();
            }

            @Override // org.chromium.net.httpflags.FlagValue.ConstrainedValueOrBuilder
            public boolean getApplyEvenIfCronetTelemetryDisabled() {
                return ((ConstrainedValue) this.instance).getApplyEvenIfCronetTelemetryDisabled();
            }

            @Override // org.chromium.net.httpflags.FlagValue.ConstrainedValueOrBuilder
            public boolean getBoolValue() {
                return ((ConstrainedValue) this.instance).getBoolValue();
            }

            @Override // org.chromium.net.httpflags.FlagValue.ConstrainedValueOrBuilder
            public AbstractC2663k getBytesValue() {
                return ((ConstrainedValue) this.instance).getBytesValue();
            }

            @Override // org.chromium.net.httpflags.FlagValue.ConstrainedValueOrBuilder
            public float getFloatValue() {
                return ((ConstrainedValue) this.instance).getFloatValue();
            }

            @Override // org.chromium.net.httpflags.FlagValue.ConstrainedValueOrBuilder
            public long getIntValue() {
                return ((ConstrainedValue) this.instance).getIntValue();
            }

            @Override // org.chromium.net.httpflags.FlagValue.ConstrainedValueOrBuilder
            public String getMinVersion() {
                return ((ConstrainedValue) this.instance).getMinVersion();
            }

            @Override // org.chromium.net.httpflags.FlagValue.ConstrainedValueOrBuilder
            public AbstractC2663k getMinVersionBytes() {
                return ((ConstrainedValue) this.instance).getMinVersionBytes();
            }

            @Override // org.chromium.net.httpflags.FlagValue.ConstrainedValueOrBuilder
            public String getStringValue() {
                return ((ConstrainedValue) this.instance).getStringValue();
            }

            @Override // org.chromium.net.httpflags.FlagValue.ConstrainedValueOrBuilder
            public AbstractC2663k getStringValueBytes() {
                return ((ConstrainedValue) this.instance).getStringValueBytes();
            }

            @Override // org.chromium.net.httpflags.FlagValue.ConstrainedValueOrBuilder
            public ValueCase getValueCase() {
                return ((ConstrainedValue) this.instance).getValueCase();
            }

            @Override // org.chromium.net.httpflags.FlagValue.ConstrainedValueOrBuilder
            public boolean hasAppId() {
                return ((ConstrainedValue) this.instance).hasAppId();
            }

            @Override // org.chromium.net.httpflags.FlagValue.ConstrainedValueOrBuilder
            public boolean hasApplyEvenIfCronetTelemetryDisabled() {
                return ((ConstrainedValue) this.instance).hasApplyEvenIfCronetTelemetryDisabled();
            }

            @Override // org.chromium.net.httpflags.FlagValue.ConstrainedValueOrBuilder
            public boolean hasBoolValue() {
                return ((ConstrainedValue) this.instance).hasBoolValue();
            }

            @Override // org.chromium.net.httpflags.FlagValue.ConstrainedValueOrBuilder
            public boolean hasBytesValue() {
                return ((ConstrainedValue) this.instance).hasBytesValue();
            }

            @Override // org.chromium.net.httpflags.FlagValue.ConstrainedValueOrBuilder
            public boolean hasFloatValue() {
                return ((ConstrainedValue) this.instance).hasFloatValue();
            }

            @Override // org.chromium.net.httpflags.FlagValue.ConstrainedValueOrBuilder
            public boolean hasIntValue() {
                return ((ConstrainedValue) this.instance).hasIntValue();
            }

            @Override // org.chromium.net.httpflags.FlagValue.ConstrainedValueOrBuilder
            public boolean hasMinVersion() {
                return ((ConstrainedValue) this.instance).hasMinVersion();
            }

            @Override // org.chromium.net.httpflags.FlagValue.ConstrainedValueOrBuilder
            public boolean hasStringValue() {
                return ((ConstrainedValue) this.instance).hasStringValue();
            }

            public Builder setAppId(String str) {
                copyOnWrite();
                ((ConstrainedValue) this.instance).setAppId(str);
                return this;
            }

            public Builder setAppIdBytes(AbstractC2663k abstractC2663k) {
                copyOnWrite();
                ((ConstrainedValue) this.instance).setAppIdBytes(abstractC2663k);
                return this;
            }

            public Builder setApplyEvenIfCronetTelemetryDisabled(boolean z5) {
                copyOnWrite();
                ((ConstrainedValue) this.instance).setApplyEvenIfCronetTelemetryDisabled(z5);
                return this;
            }

            public Builder setBoolValue(boolean z5) {
                copyOnWrite();
                ((ConstrainedValue) this.instance).setBoolValue(z5);
                return this;
            }

            public Builder setBytesValue(AbstractC2663k abstractC2663k) {
                copyOnWrite();
                ((ConstrainedValue) this.instance).setBytesValue(abstractC2663k);
                return this;
            }

            public Builder setFloatValue(float f6) {
                copyOnWrite();
                ((ConstrainedValue) this.instance).setFloatValue(f6);
                return this;
            }

            public Builder setIntValue(long j10) {
                copyOnWrite();
                ((ConstrainedValue) this.instance).setIntValue(j10);
                return this;
            }

            public Builder setMinVersion(String str) {
                copyOnWrite();
                ((ConstrainedValue) this.instance).setMinVersion(str);
                return this;
            }

            public Builder setMinVersionBytes(AbstractC2663k abstractC2663k) {
                copyOnWrite();
                ((ConstrainedValue) this.instance).setMinVersionBytes(abstractC2663k);
                return this;
            }

            public Builder setStringValue(String str) {
                copyOnWrite();
                ((ConstrainedValue) this.instance).setStringValue(str);
                return this;
            }

            public Builder setStringValueBytes(AbstractC2663k abstractC2663k) {
                copyOnWrite();
                ((ConstrainedValue) this.instance).setStringValueBytes(abstractC2663k);
                return this;
            }

            private Builder() {
                super(ConstrainedValue.DEFAULT_INSTANCE);
            }
        }

        public enum ValueCase {
            BOOL_VALUE(3),
            INT_VALUE(4),
            FLOAT_VALUE(5),
            STRING_VALUE(6),
            BYTES_VALUE(7),
            VALUE_NOT_SET(0);

            private final int value;

            ValueCase(int i10) {
                this.value = i10;
            }

            public static ValueCase forNumber(int i10) {
                if (i10 == 0) {
                    return VALUE_NOT_SET;
                }
                if (i10 == 3) {
                    return BOOL_VALUE;
                }
                if (i10 == 4) {
                    return INT_VALUE;
                }
                if (i10 == 5) {
                    return FLOAT_VALUE;
                }
                if (i10 == 6) {
                    return STRING_VALUE;
                }
                if (i10 != 7) {
                    return null;
                }
                return BYTES_VALUE;
            }

            public int getNumber() {
                return this.value;
            }

            @Deprecated
            public static ValueCase valueOf(int i10) {
                return forNumber(i10);
            }
        }

        static {
            ConstrainedValue constrainedValue = new ConstrainedValue();
            DEFAULT_INSTANCE = constrainedValue;
            J.registerDefaultInstance(ConstrainedValue.class, constrainedValue);
        }

        private ConstrainedValue() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearAppId() {
            this.bitField0_ &= -2;
            this.appId_ = getDefaultInstance().getAppId();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearApplyEvenIfCronetTelemetryDisabled() {
            this.bitField0_ &= -5;
            this.applyEvenIfCronetTelemetryDisabled_ = false;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearBoolValue() {
            if (this.valueCase_ == 3) {
                this.valueCase_ = 0;
                this.value_ = null;
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearBytesValue() {
            if (this.valueCase_ == 7) {
                this.valueCase_ = 0;
                this.value_ = null;
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearFloatValue() {
            if (this.valueCase_ == 5) {
                this.valueCase_ = 0;
                this.value_ = null;
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearIntValue() {
            if (this.valueCase_ == 4) {
                this.valueCase_ = 0;
                this.value_ = null;
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearMinVersion() {
            this.bitField0_ &= -3;
            this.minVersion_ = getDefaultInstance().getMinVersion();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearStringValue() {
            if (this.valueCase_ == 6) {
                this.valueCase_ = 0;
                this.value_ = null;
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearValue() {
            this.valueCase_ = 0;
            this.value_ = null;
        }

        public static ConstrainedValue getDefaultInstance() {
            return DEFAULT_INSTANCE;
        }

        public static Builder newBuilder() {
            return (Builder) DEFAULT_INSTANCE.createBuilder();
        }

        public static ConstrainedValue parseDelimitedFrom(InputStream inputStream) throws IOException {
            return (ConstrainedValue) J.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream);
        }

        public static ConstrainedValue parseFrom(ByteBuffer byteBuffer) throws W {
            return (ConstrainedValue) J.parseFrom(DEFAULT_INSTANCE, byteBuffer);
        }

        public static InterfaceC2681t0 parser() {
            return DEFAULT_INSTANCE.getParserForType();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setAppId(String str) {
            str.getClass();
            this.bitField0_ |= 1;
            this.appId_ = str;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setAppIdBytes(AbstractC2663k abstractC2663k) {
            this.appId_ = abstractC2663k.B();
            this.bitField0_ |= 1;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setApplyEvenIfCronetTelemetryDisabled(boolean z5) {
            this.bitField0_ |= 4;
            this.applyEvenIfCronetTelemetryDisabled_ = z5;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setBoolValue(boolean z5) {
            this.valueCase_ = 3;
            this.value_ = Boolean.valueOf(z5);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setBytesValue(AbstractC2663k abstractC2663k) {
            abstractC2663k.getClass();
            this.valueCase_ = 7;
            this.value_ = abstractC2663k;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setFloatValue(float f6) {
            this.valueCase_ = 5;
            this.value_ = Float.valueOf(f6);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setIntValue(long j10) {
            this.valueCase_ = 4;
            this.value_ = Long.valueOf(j10);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setMinVersion(String str) {
            str.getClass();
            this.bitField0_ |= 2;
            this.minVersion_ = str;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setMinVersionBytes(AbstractC2663k abstractC2663k) {
            this.minVersion_ = abstractC2663k.B();
            this.bitField0_ |= 2;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setStringValue(String str) {
            str.getClass();
            this.valueCase_ = 6;
            this.value_ = str;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setStringValueBytes(AbstractC2663k abstractC2663k) {
            this.value_ = abstractC2663k.B();
            this.valueCase_ = 6;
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
                    return J.newMessageInfo(DEFAULT_INSTANCE, "\u0001\b\u0001\u0001\u0001\b\b\u0000\u0000\u0000\u0001ဈ\u0000\u0002ဈ\u0001\u0003:\u0000\u00045\u0000\u00054\u0000\u0006;\u0000\u0007=\u0000\bဇ\u0002", new Object[]{"value_", "valueCase_", "bitField0_", "appId_", "minVersion_", "applyEvenIfCronetTelemetryDisabled_"});
                case 3:
                    return new ConstrainedValue();
                case 4:
                    return new Builder(0);
                case 5:
                    return DEFAULT_INSTANCE;
                case 6:
                    InterfaceC2681t0 interfaceC2681t02 = PARSER;
                    if (interfaceC2681t02 != null) {
                        return interfaceC2681t02;
                    }
                    synchronized (ConstrainedValue.class) {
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

        @Override // org.chromium.net.httpflags.FlagValue.ConstrainedValueOrBuilder
        public String getAppId() {
            return this.appId_;
        }

        @Override // org.chromium.net.httpflags.FlagValue.ConstrainedValueOrBuilder
        public AbstractC2663k getAppIdBytes() {
            return AbstractC2663k.s(this.appId_);
        }

        @Override // org.chromium.net.httpflags.FlagValue.ConstrainedValueOrBuilder
        public boolean getApplyEvenIfCronetTelemetryDisabled() {
            return this.applyEvenIfCronetTelemetryDisabled_;
        }

        @Override // org.chromium.net.httpflags.FlagValue.ConstrainedValueOrBuilder
        public boolean getBoolValue() {
            if (this.valueCase_ == 3) {
                return ((Boolean) this.value_).booleanValue();
            }
            return false;
        }

        @Override // org.chromium.net.httpflags.FlagValue.ConstrainedValueOrBuilder
        public AbstractC2663k getBytesValue() {
            return this.valueCase_ == 7 ? (AbstractC2663k) this.value_ : AbstractC2663k.f33463b;
        }

        @Override // org.chromium.net.httpflags.FlagValue.ConstrainedValueOrBuilder
        public float getFloatValue() {
            return this.valueCase_ == 5 ? ((Float) this.value_).floatValue() : BitmapDescriptorFactory.HUE_RED;
        }

        @Override // org.chromium.net.httpflags.FlagValue.ConstrainedValueOrBuilder
        public long getIntValue() {
            if (this.valueCase_ == 4) {
                return ((Long) this.value_).longValue();
            }
            return 0L;
        }

        @Override // org.chromium.net.httpflags.FlagValue.ConstrainedValueOrBuilder
        public String getMinVersion() {
            return this.minVersion_;
        }

        @Override // org.chromium.net.httpflags.FlagValue.ConstrainedValueOrBuilder
        public AbstractC2663k getMinVersionBytes() {
            return AbstractC2663k.s(this.minVersion_);
        }

        @Override // org.chromium.net.httpflags.FlagValue.ConstrainedValueOrBuilder
        public String getStringValue() {
            return this.valueCase_ == 6 ? (String) this.value_ : "";
        }

        @Override // org.chromium.net.httpflags.FlagValue.ConstrainedValueOrBuilder
        public AbstractC2663k getStringValueBytes() {
            return AbstractC2663k.s(this.valueCase_ == 6 ? (String) this.value_ : "");
        }

        @Override // org.chromium.net.httpflags.FlagValue.ConstrainedValueOrBuilder
        public ValueCase getValueCase() {
            return ValueCase.forNumber(this.valueCase_);
        }

        @Override // org.chromium.net.httpflags.FlagValue.ConstrainedValueOrBuilder
        public boolean hasAppId() {
            return (this.bitField0_ & 1) != 0;
        }

        @Override // org.chromium.net.httpflags.FlagValue.ConstrainedValueOrBuilder
        public boolean hasApplyEvenIfCronetTelemetryDisabled() {
            return (this.bitField0_ & 4) != 0;
        }

        @Override // org.chromium.net.httpflags.FlagValue.ConstrainedValueOrBuilder
        public boolean hasBoolValue() {
            return this.valueCase_ == 3;
        }

        @Override // org.chromium.net.httpflags.FlagValue.ConstrainedValueOrBuilder
        public boolean hasBytesValue() {
            return this.valueCase_ == 7;
        }

        @Override // org.chromium.net.httpflags.FlagValue.ConstrainedValueOrBuilder
        public boolean hasFloatValue() {
            return this.valueCase_ == 5;
        }

        @Override // org.chromium.net.httpflags.FlagValue.ConstrainedValueOrBuilder
        public boolean hasIntValue() {
            return this.valueCase_ == 4;
        }

        @Override // org.chromium.net.httpflags.FlagValue.ConstrainedValueOrBuilder
        public boolean hasMinVersion() {
            return (this.bitField0_ & 2) != 0;
        }

        @Override // org.chromium.net.httpflags.FlagValue.ConstrainedValueOrBuilder
        public boolean hasStringValue() {
            return this.valueCase_ == 6;
        }

        public static Builder newBuilder(ConstrainedValue constrainedValue) {
            return (Builder) DEFAULT_INSTANCE.createBuilder(constrainedValue);
        }

        public static ConstrainedValue parseDelimitedFrom(InputStream inputStream, C2688x c2688x) throws IOException {
            return (ConstrainedValue) J.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream, c2688x);
        }

        public static ConstrainedValue parseFrom(ByteBuffer byteBuffer, C2688x c2688x) throws W {
            return (ConstrainedValue) J.parseFrom(DEFAULT_INSTANCE, byteBuffer, c2688x);
        }

        public static ConstrainedValue parseFrom(AbstractC2663k abstractC2663k) throws W {
            return (ConstrainedValue) J.parseFrom(DEFAULT_INSTANCE, abstractC2663k);
        }

        public static ConstrainedValue parseFrom(AbstractC2663k abstractC2663k, C2688x c2688x) throws W {
            return (ConstrainedValue) J.parseFrom(DEFAULT_INSTANCE, abstractC2663k, c2688x);
        }

        public static ConstrainedValue parseFrom(byte[] bArr) throws W {
            return (ConstrainedValue) J.parseFrom(DEFAULT_INSTANCE, bArr);
        }

        public static ConstrainedValue parseFrom(byte[] bArr, C2688x c2688x) throws W {
            return (ConstrainedValue) J.parseFrom(DEFAULT_INSTANCE, bArr, c2688x);
        }

        public static ConstrainedValue parseFrom(InputStream inputStream) throws IOException {
            return (ConstrainedValue) J.parseFrom(DEFAULT_INSTANCE, inputStream);
        }

        public static ConstrainedValue parseFrom(InputStream inputStream, C2688x c2688x) throws IOException {
            return (ConstrainedValue) J.parseFrom(DEFAULT_INSTANCE, inputStream, c2688x);
        }

        public static ConstrainedValue parseFrom(AbstractC2671o abstractC2671o) throws IOException {
            return (ConstrainedValue) J.parseFrom(DEFAULT_INSTANCE, abstractC2671o);
        }

        public static ConstrainedValue parseFrom(AbstractC2671o abstractC2671o, C2688x c2688x) throws IOException {
            return (ConstrainedValue) J.parseFrom(DEFAULT_INSTANCE, abstractC2671o, c2688x);
        }
    }

    /* loaded from: classes4.dex */
    public interface ConstrainedValueOrBuilder extends InterfaceC2670n0 {
        String getAppId();

        AbstractC2663k getAppIdBytes();

        boolean getApplyEvenIfCronetTelemetryDisabled();

        boolean getBoolValue();

        AbstractC2663k getBytesValue();

        @Override // com.google.protobuf.InterfaceC2670n0
        /* synthetic */ InterfaceC2668m0 getDefaultInstanceForType();

        float getFloatValue();

        long getIntValue();

        String getMinVersion();

        AbstractC2663k getMinVersionBytes();

        String getStringValue();

        AbstractC2663k getStringValueBytes();

        ConstrainedValue.ValueCase getValueCase();

        boolean hasAppId();

        boolean hasApplyEvenIfCronetTelemetryDisabled();

        boolean hasBoolValue();

        boolean hasBytesValue();

        boolean hasFloatValue();

        boolean hasIntValue();

        boolean hasMinVersion();

        boolean hasStringValue();

        /* synthetic */ boolean isInitialized();
    }

    static {
        FlagValue flagValue = new FlagValue();
        DEFAULT_INSTANCE = flagValue;
        J.registerDefaultInstance(FlagValue.class, flagValue);
    }

    private FlagValue() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void addAllConstrainedValues(Iterable<? extends ConstrainedValue> iterable) {
        ensureConstrainedValuesIsMutable();
        AbstractC2647c.addAll((Iterable) iterable, (List) this.constrainedValues_);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void addConstrainedValues(ConstrainedValue constrainedValue) {
        constrainedValue.getClass();
        ensureConstrainedValuesIsMutable();
        this.constrainedValues_.add(constrainedValue);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearConstrainedValues() {
        this.constrainedValues_ = J.emptyProtobufList();
    }

    private void ensureConstrainedValuesIsMutable() {
        U u = this.constrainedValues_;
        if (((AbstractC2649d) u).f33442a) {
            return;
        }
        this.constrainedValues_ = J.mutableCopy(u);
    }

    public static FlagValue getDefaultInstance() {
        return DEFAULT_INSTANCE;
    }

    public static Builder newBuilder() {
        return (Builder) DEFAULT_INSTANCE.createBuilder();
    }

    public static FlagValue parseDelimitedFrom(InputStream inputStream) throws IOException {
        return (FlagValue) J.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream);
    }

    public static FlagValue parseFrom(ByteBuffer byteBuffer) throws W {
        return (FlagValue) J.parseFrom(DEFAULT_INSTANCE, byteBuffer);
    }

    public static InterfaceC2681t0 parser() {
        return DEFAULT_INSTANCE.getParserForType();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void removeConstrainedValues(int i10) {
        ensureConstrainedValuesIsMutable();
        this.constrainedValues_.remove(i10);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setConstrainedValues(int i10, ConstrainedValue constrainedValue) {
        constrainedValue.getClass();
        ensureConstrainedValuesIsMutable();
        this.constrainedValues_.set(i10, constrainedValue);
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
                return J.newMessageInfo(DEFAULT_INSTANCE, "\u0001\u0001\u0000\u0000\b\b\u0001\u0000\u0001\u0000\b\u001b", new Object[]{"constrainedValues_", ConstrainedValue.class});
            case 3:
                return new FlagValue();
            case 4:
                return new Builder(0);
            case 5:
                return DEFAULT_INSTANCE;
            case 6:
                InterfaceC2681t0 interfaceC2681t02 = PARSER;
                if (interfaceC2681t02 != null) {
                    return interfaceC2681t02;
                }
                synchronized (FlagValue.class) {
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

    @Override // org.chromium.net.httpflags.FlagValueOrBuilder
    public ConstrainedValue getConstrainedValues(int i10) {
        return (ConstrainedValue) this.constrainedValues_.get(i10);
    }

    @Override // org.chromium.net.httpflags.FlagValueOrBuilder
    public int getConstrainedValuesCount() {
        return this.constrainedValues_.size();
    }

    @Override // org.chromium.net.httpflags.FlagValueOrBuilder
    public List<ConstrainedValue> getConstrainedValuesList() {
        return this.constrainedValues_;
    }

    public ConstrainedValueOrBuilder getConstrainedValuesOrBuilder(int i10) {
        return (ConstrainedValueOrBuilder) this.constrainedValues_.get(i10);
    }

    public List<? extends ConstrainedValueOrBuilder> getConstrainedValuesOrBuilderList() {
        return this.constrainedValues_;
    }

    public static Builder newBuilder(FlagValue flagValue) {
        return (Builder) DEFAULT_INSTANCE.createBuilder(flagValue);
    }

    public static FlagValue parseDelimitedFrom(InputStream inputStream, C2688x c2688x) throws IOException {
        return (FlagValue) J.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream, c2688x);
    }

    public static FlagValue parseFrom(ByteBuffer byteBuffer, C2688x c2688x) throws W {
        return (FlagValue) J.parseFrom(DEFAULT_INSTANCE, byteBuffer, c2688x);
    }

    public static FlagValue parseFrom(AbstractC2663k abstractC2663k) throws W {
        return (FlagValue) J.parseFrom(DEFAULT_INSTANCE, abstractC2663k);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void addConstrainedValues(int i10, ConstrainedValue constrainedValue) {
        constrainedValue.getClass();
        ensureConstrainedValuesIsMutable();
        this.constrainedValues_.add(i10, constrainedValue);
    }

    public static FlagValue parseFrom(AbstractC2663k abstractC2663k, C2688x c2688x) throws W {
        return (FlagValue) J.parseFrom(DEFAULT_INSTANCE, abstractC2663k, c2688x);
    }

    public static FlagValue parseFrom(byte[] bArr) throws W {
        return (FlagValue) J.parseFrom(DEFAULT_INSTANCE, bArr);
    }

    public static FlagValue parseFrom(byte[] bArr, C2688x c2688x) throws W {
        return (FlagValue) J.parseFrom(DEFAULT_INSTANCE, bArr, c2688x);
    }

    public static FlagValue parseFrom(InputStream inputStream) throws IOException {
        return (FlagValue) J.parseFrom(DEFAULT_INSTANCE, inputStream);
    }

    public static FlagValue parseFrom(InputStream inputStream, C2688x c2688x) throws IOException {
        return (FlagValue) J.parseFrom(DEFAULT_INSTANCE, inputStream, c2688x);
    }

    public static FlagValue parseFrom(AbstractC2671o abstractC2671o) throws IOException {
        return (FlagValue) J.parseFrom(DEFAULT_INSTANCE, abstractC2671o);
    }

    public static FlagValue parseFrom(AbstractC2671o abstractC2671o, C2688x c2688x) throws IOException {
        return (FlagValue) J.parseFrom(DEFAULT_INSTANCE, abstractC2671o, c2688x);
    }
}
