package org.mp4parser.boxes.iso14496.part1.objectdescriptors;

import com.google.android.material.button.MaterialButton;
import com.huawei.hms.adapter.internal.AvailableCode;
import com.huawei.hms.support.api.entity.core.JosStatusCodes;
import com.oppwa.mobile.connect.BuildConfig;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;
import zm.a;

@Descriptor(objectTypeIndication = 64, tags = {5})
/* loaded from: classes4.dex */
public class AudioSpecificConfig extends BaseDescriptor {
    public boolean aacScalefactorDataResilienceFlag;
    public boolean aacSectionDataResilienceFlag;
    public boolean aacSpectralDataResilienceFlag;
    public int audioObjectType;
    public int channelConfiguration;
    byte[] configBytes;
    public int coreCoderDelay;
    public int dependsOnCoreCoder;
    public int directMapping;
    public ELDSpecificConfig eldSpecificConfig;
    public int epConfig;
    public int erHvxcExtensionFlag;
    public int extensionAudioObjectType;
    public int extensionChannelConfiguration;
    public int extensionFlag;
    public int extensionFlag3;
    public int extensionSamplingFrequency;
    public int fillBits;
    public int frameLengthFlag;
    public boolean gaSpecificConfig;
    public int hilnContMode;
    public int hilnEnhaLayer;
    public int hilnEnhaQuantMode;
    public int hilnFrameLength;
    public int hilnMaxNumLine;
    public int hilnQuantMode;
    public int hilnSampleRateCode;
    public int hvxcRateMode;
    public int hvxcVarMode;
    public int isBaseLayer;
    public int layerNr;
    public int layer_length;
    public int numOfSubFrame;
    public int origExtensionAudioObjectType;
    public int originalAudioObjectType;
    public int paraExtensionFlag;
    public int paraMode;
    public boolean parametricSpecificConfig;
    public boolean psPresentFlag;
    public int sacPayloadEmbedding;
    public int samplingFrequency;
    public int samplingFrequencyIndex;
    public boolean sbrPresentFlag;
    public int var_ScalableFlag;
    public static Map<Integer, Integer> samplingFrequencyIndexMap = new HashMap();
    public static Map<Integer, String> audioObjectTypeMap = new HashMap();
    public int extensionSamplingFrequencyIndex = -1;
    public int syncExtensionType = -1;
    public int innerSyncExtensionType = -1;
    public int outerSyncExtensionType = -1;
    boolean parsed = false;

    public class ELDSpecificConfig {
        private static final int ELDEXT_TERM = 0;
        public boolean aacScalefactorDataResilienceFlag;
        public boolean aacSectionDataResilienceFlag;
        public boolean aacSpectralDataResilienceFlag;
        public boolean frameLengthFlag;
        public boolean ldSbrCrcFlag;
        public boolean ldSbrPresentFlag;
        public boolean ldSbrSamplingRate;

        public ELDSpecificConfig(int i10, BitReaderBuffer bitReaderBuffer) {
            int i11;
            this.frameLengthFlag = bitReaderBuffer.readBool();
            this.aacSectionDataResilienceFlag = bitReaderBuffer.readBool();
            this.aacScalefactorDataResilienceFlag = bitReaderBuffer.readBool();
            this.aacSpectralDataResilienceFlag = bitReaderBuffer.readBool();
            boolean readBool = bitReaderBuffer.readBool();
            this.ldSbrPresentFlag = readBool;
            if (readBool) {
                this.ldSbrSamplingRate = bitReaderBuffer.readBool();
                this.ldSbrCrcFlag = bitReaderBuffer.readBool();
                ld_sbr_header(i10, bitReaderBuffer);
            }
            while (bitReaderBuffer.readBits(4) != 0) {
                int readBits = bitReaderBuffer.readBits(4);
                if (readBits == 15) {
                    i11 = bitReaderBuffer.readBits(8);
                    readBits += i11;
                } else {
                    i11 = 0;
                }
                if (i11 == 255) {
                    readBits += bitReaderBuffer.readBits(16);
                }
                for (int i12 = 0; i12 < readBits; i12++) {
                    bitReaderBuffer.readBits(8);
                }
            }
        }

        public void ld_sbr_header(int i10, BitReaderBuffer bitReaderBuffer) {
            int i11;
            switch (i10) {
                case 1:
                case 2:
                    i11 = 1;
                    break;
                case 3:
                    i11 = 2;
                    break;
                case 4:
                case 5:
                case 6:
                    i11 = 3;
                    break;
                case 7:
                    i11 = 4;
                    break;
                default:
                    i11 = 0;
                    break;
            }
            for (int i12 = 0; i12 < i11; i12++) {
                AudioSpecificConfig.this.new sbr_header(bitReaderBuffer);
            }
        }
    }

    public class sbr_header {
        public boolean bs_alter_scale;
        public boolean bs_amp_res;
        public int bs_freq_scale;
        public boolean bs_header_extra_1;
        public boolean bs_header_extra_2;
        public boolean bs_interpol_freq;
        public int bs_limiter_bands;
        public int bs_limiter_gains;
        public int bs_noise_bands;
        public int bs_reserved;
        public boolean bs_smoothing_mode;
        public int bs_start_freq;
        public int bs_stop_freq;
        public int bs_xover_band;

        public sbr_header(BitReaderBuffer bitReaderBuffer) {
            this.bs_amp_res = bitReaderBuffer.readBool();
            this.bs_start_freq = bitReaderBuffer.readBits(4);
            this.bs_stop_freq = bitReaderBuffer.readBits(4);
            this.bs_xover_band = bitReaderBuffer.readBits(3);
            this.bs_reserved = bitReaderBuffer.readBits(2);
            this.bs_header_extra_1 = bitReaderBuffer.readBool();
            this.bs_header_extra_2 = bitReaderBuffer.readBool();
            if (this.bs_header_extra_1) {
                this.bs_freq_scale = bitReaderBuffer.readBits(2);
                this.bs_alter_scale = bitReaderBuffer.readBool();
                this.bs_noise_bands = bitReaderBuffer.readBits(2);
            }
            if (this.bs_header_extra_2) {
                this.bs_limiter_bands = bitReaderBuffer.readBits(2);
                this.bs_limiter_gains = bitReaderBuffer.readBits(2);
                this.bs_interpol_freq = bitReaderBuffer.readBool();
            }
            this.bs_smoothing_mode = bitReaderBuffer.readBool();
        }
    }

    static {
        samplingFrequencyIndexMap.put(0, 96000);
        samplingFrequencyIndexMap.put(1, 88200);
        samplingFrequencyIndexMap.put(2, 64000);
        samplingFrequencyIndexMap.put(3, 48000);
        samplingFrequencyIndexMap.put(4, 44100);
        samplingFrequencyIndexMap.put(5, 32000);
        samplingFrequencyIndexMap.put(6, 24000);
        samplingFrequencyIndexMap.put(7, 22050);
        samplingFrequencyIndexMap.put(8, 16000);
        samplingFrequencyIndexMap.put(9, 12000);
        samplingFrequencyIndexMap.put(10, 11025);
        samplingFrequencyIndexMap.put(11, Integer.valueOf(JosStatusCodes.RTN_CODE_COMMON_ERROR));
        audioObjectTypeMap.put(1, "AAC main");
        audioObjectTypeMap.put(2, "AAC LC");
        audioObjectTypeMap.put(3, "AAC SSR");
        audioObjectTypeMap.put(4, "AAC LTP");
        audioObjectTypeMap.put(5, "SBR");
        audioObjectTypeMap.put(6, "AAC Scalable");
        audioObjectTypeMap.put(7, "TwinVQ");
        audioObjectTypeMap.put(8, "CELP");
        audioObjectTypeMap.put(9, "HVXC");
        audioObjectTypeMap.put(10, "(reserved)");
        audioObjectTypeMap.put(11, "(reserved)");
        audioObjectTypeMap.put(12, "TTSI");
        audioObjectTypeMap.put(13, "Main synthetic");
        audioObjectTypeMap.put(14, "Wavetable synthesis");
        audioObjectTypeMap.put(15, "General MIDI");
        audioObjectTypeMap.put(16, "Algorithmic Synthesis and Audio FX");
        audioObjectTypeMap.put(17, "ER AAC LC");
        audioObjectTypeMap.put(18, "(reserved)");
        audioObjectTypeMap.put(19, "ER AAC LTP");
        audioObjectTypeMap.put(20, "ER AAC Scalable");
        audioObjectTypeMap.put(21, "ER TwinVQ");
        audioObjectTypeMap.put(22, "ER BSAC");
        audioObjectTypeMap.put(23, "ER AAC LD");
        audioObjectTypeMap.put(24, "ER CELP");
        audioObjectTypeMap.put(25, "ER HVXC");
        audioObjectTypeMap.put(26, "ER HILN");
        audioObjectTypeMap.put(27, "ER Parametric");
        audioObjectTypeMap.put(28, "SSC");
        audioObjectTypeMap.put(29, "PS");
        audioObjectTypeMap.put(30, "MPEG Surround");
        audioObjectTypeMap.put(31, "(escape)");
        audioObjectTypeMap.put(32, "Layer-1");
        audioObjectTypeMap.put(33, "Layer-2");
        audioObjectTypeMap.put(34, "Layer-3");
        audioObjectTypeMap.put(35, "DST");
        audioObjectTypeMap.put(36, "ALS");
        audioObjectTypeMap.put(37, "SLS");
        audioObjectTypeMap.put(38, "SLS non-core");
        audioObjectTypeMap.put(39, "ER AAC ELD");
        audioObjectTypeMap.put(40, "SMR Simple");
        audioObjectTypeMap.put(41, "SMR Main");
    }

    public AudioSpecificConfig() {
        this.tag = 5;
    }

    private int gaSpecificConfigSize() {
        int i10 = this.dependsOnCoreCoder == 1 ? 16 : 2;
        int i11 = i10 + 1;
        if (this.channelConfiguration == 0) {
            throw new UnsupportedOperationException("can't parse program_config_element yet");
        }
        int i12 = this.audioObjectType;
        if (i12 == 6 || i12 == 20) {
            i11 = i10 + 4;
        }
        if (this.extensionFlag != 1) {
            return i11;
        }
        if (i12 == 22) {
            i11 += 16;
        }
        if (i12 == 17 || i12 == 19 || i12 == 20 || i12 == 23) {
            i11 += 3;
        }
        int i13 = i11 + 1;
        if (this.extensionFlag3 != 1) {
            return i13;
        }
        throw new RuntimeException("Not implemented");
    }

    private static int getAudioObjectType(BitReaderBuffer bitReaderBuffer) throws IOException {
        int readBits = bitReaderBuffer.readBits(5);
        return readBits == 31 ? bitReaderBuffer.readBits(6) + 32 : readBits;
    }

    private void parseErHvxcConfig(int i10, int i11, int i12, BitReaderBuffer bitReaderBuffer) throws IOException {
        this.hvxcVarMode = bitReaderBuffer.readBits(1);
        this.hvxcRateMode = bitReaderBuffer.readBits(2);
        int readBits = bitReaderBuffer.readBits(1);
        this.erHvxcExtensionFlag = readBits;
        if (readBits == 1) {
            this.var_ScalableFlag = bitReaderBuffer.readBits(1);
        }
    }

    private void parseGaSpecificConfig(int i10, int i11, int i12, BitReaderBuffer bitReaderBuffer) throws IOException {
        this.frameLengthFlag = bitReaderBuffer.readBits(1);
        int readBits = bitReaderBuffer.readBits(1);
        this.dependsOnCoreCoder = readBits;
        if (readBits == 1) {
            this.coreCoderDelay = bitReaderBuffer.readBits(14);
        }
        this.extensionFlag = bitReaderBuffer.readBits(1);
        if (i11 == 0) {
            throw new UnsupportedOperationException("can't parse program_config_element yet");
        }
        if (i12 == 6 || i12 == 20) {
            this.layerNr = bitReaderBuffer.readBits(3);
        }
        if (this.extensionFlag == 1) {
            if (i12 == 22) {
                this.numOfSubFrame = bitReaderBuffer.readBits(5);
                this.layer_length = bitReaderBuffer.readBits(11);
            }
            if (i12 == 17 || i12 == 19 || i12 == 20 || i12 == 23) {
                this.aacSectionDataResilienceFlag = bitReaderBuffer.readBool();
                this.aacScalefactorDataResilienceFlag = bitReaderBuffer.readBool();
                this.aacSpectralDataResilienceFlag = bitReaderBuffer.readBool();
            }
            int readBits2 = bitReaderBuffer.readBits(1);
            this.extensionFlag3 = readBits2;
            if (readBits2 == 1) {
                throw new RuntimeException("not yet implemented");
            }
        }
        this.gaSpecificConfig = true;
    }

    private void parseHilnConfig(int i10, int i11, int i12, BitReaderBuffer bitReaderBuffer) throws IOException {
        this.hilnQuantMode = bitReaderBuffer.readBits(1);
        this.hilnMaxNumLine = bitReaderBuffer.readBits(8);
        this.hilnSampleRateCode = bitReaderBuffer.readBits(4);
        this.hilnFrameLength = bitReaderBuffer.readBits(12);
        this.hilnContMode = bitReaderBuffer.readBits(2);
    }

    private void parseHilnEnexConfig(int i10, int i11, int i12, BitReaderBuffer bitReaderBuffer) throws IOException {
        int readBits = bitReaderBuffer.readBits(1);
        this.hilnEnhaLayer = readBits;
        if (readBits == 1) {
            this.hilnEnhaQuantMode = bitReaderBuffer.readBits(2);
        }
    }

    private void parseParaConfig(int i10, int i11, int i12, BitReaderBuffer bitReaderBuffer) throws IOException {
        int readBits = bitReaderBuffer.readBits(2);
        this.paraMode = readBits;
        if (readBits != 1) {
            parseErHvxcConfig(i10, i11, i12, bitReaderBuffer);
        }
        if (this.paraMode != 0) {
            parseHilnConfig(i10, i11, i12, bitReaderBuffer);
        }
        this.paraExtensionFlag = bitReaderBuffer.readBits(1);
        this.parametricSpecificConfig = true;
    }

    private void parseParametricSpecificConfig(int i10, int i11, int i12, BitReaderBuffer bitReaderBuffer) throws IOException {
        int readBits = bitReaderBuffer.readBits(1);
        this.isBaseLayer = readBits;
        if (readBits == 1) {
            parseParaConfig(i10, i11, i12, bitReaderBuffer);
        } else {
            parseHilnEnexConfig(i10, i11, i12, bitReaderBuffer);
        }
    }

    private static void writeAudioObjectType(int i10, BitWriterBuffer bitWriterBuffer) {
        if (i10 < 32) {
            bitWriterBuffer.writeBits(i10, 5);
        } else {
            bitWriterBuffer.writeBits(31, 5);
            bitWriterBuffer.writeBits(i10 - 32, 6);
        }
    }

    private void writeGaSpecificConfig(BitWriterBuffer bitWriterBuffer) {
        bitWriterBuffer.writeBits(this.frameLengthFlag, 1);
        bitWriterBuffer.writeBits(this.dependsOnCoreCoder, 1);
        if (this.dependsOnCoreCoder == 1) {
            bitWriterBuffer.writeBits(this.coreCoderDelay, 14);
        }
        bitWriterBuffer.writeBits(this.extensionFlag, 1);
        if (this.channelConfiguration == 0) {
            throw new UnsupportedOperationException("can't parse program_config_element yet");
        }
        int i10 = this.audioObjectType;
        if (i10 == 6 || i10 == 20) {
            bitWriterBuffer.writeBits(this.layerNr, 3);
        }
        if (this.extensionFlag == 1) {
            if (this.audioObjectType == 22) {
                bitWriterBuffer.writeBits(this.numOfSubFrame, 5);
                bitWriterBuffer.writeBits(this.layer_length, 11);
            }
            int i11 = this.audioObjectType;
            if (i11 == 17 || i11 == 19 || i11 == 20 || i11 == 23) {
                bitWriterBuffer.writeBool(this.aacSectionDataResilienceFlag);
                bitWriterBuffer.writeBool(this.aacScalefactorDataResilienceFlag);
                bitWriterBuffer.writeBool(this.aacSpectralDataResilienceFlag);
            }
            bitWriterBuffer.writeBits(this.extensionFlag3, 1);
            if (this.extensionFlag3 == 1) {
                throw new RuntimeException("not yet implemented");
            }
        }
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        AudioSpecificConfig audioSpecificConfig = (AudioSpecificConfig) obj;
        return this.aacScalefactorDataResilienceFlag == audioSpecificConfig.aacScalefactorDataResilienceFlag && this.aacSectionDataResilienceFlag == audioSpecificConfig.aacSectionDataResilienceFlag && this.aacSpectralDataResilienceFlag == audioSpecificConfig.aacSpectralDataResilienceFlag && this.audioObjectType == audioSpecificConfig.audioObjectType && this.channelConfiguration == audioSpecificConfig.channelConfiguration && this.coreCoderDelay == audioSpecificConfig.coreCoderDelay && this.dependsOnCoreCoder == audioSpecificConfig.dependsOnCoreCoder && this.directMapping == audioSpecificConfig.directMapping && this.epConfig == audioSpecificConfig.epConfig && this.erHvxcExtensionFlag == audioSpecificConfig.erHvxcExtensionFlag && this.extensionAudioObjectType == audioSpecificConfig.extensionAudioObjectType && this.extensionChannelConfiguration == audioSpecificConfig.extensionChannelConfiguration && this.extensionFlag == audioSpecificConfig.extensionFlag && this.extensionFlag3 == audioSpecificConfig.extensionFlag3 && this.extensionSamplingFrequency == audioSpecificConfig.extensionSamplingFrequency && this.extensionSamplingFrequencyIndex == audioSpecificConfig.extensionSamplingFrequencyIndex && this.fillBits == audioSpecificConfig.fillBits && this.frameLengthFlag == audioSpecificConfig.frameLengthFlag && this.gaSpecificConfig == audioSpecificConfig.gaSpecificConfig && this.hilnContMode == audioSpecificConfig.hilnContMode && this.hilnEnhaLayer == audioSpecificConfig.hilnEnhaLayer && this.hilnEnhaQuantMode == audioSpecificConfig.hilnEnhaQuantMode && this.hilnFrameLength == audioSpecificConfig.hilnFrameLength && this.hilnMaxNumLine == audioSpecificConfig.hilnMaxNumLine && this.hilnQuantMode == audioSpecificConfig.hilnQuantMode && this.hilnSampleRateCode == audioSpecificConfig.hilnSampleRateCode && this.hvxcRateMode == audioSpecificConfig.hvxcRateMode && this.hvxcVarMode == audioSpecificConfig.hvxcVarMode && this.isBaseLayer == audioSpecificConfig.isBaseLayer && this.layerNr == audioSpecificConfig.layerNr && this.layer_length == audioSpecificConfig.layer_length && this.numOfSubFrame == audioSpecificConfig.numOfSubFrame && this.paraExtensionFlag == audioSpecificConfig.paraExtensionFlag && this.paraMode == audioSpecificConfig.paraMode && this.parametricSpecificConfig == audioSpecificConfig.parametricSpecificConfig && this.psPresentFlag == audioSpecificConfig.psPresentFlag && this.sacPayloadEmbedding == audioSpecificConfig.sacPayloadEmbedding && this.samplingFrequency == audioSpecificConfig.samplingFrequency && this.samplingFrequencyIndex == audioSpecificConfig.samplingFrequencyIndex && this.sbrPresentFlag == audioSpecificConfig.sbrPresentFlag && this.syncExtensionType == audioSpecificConfig.syncExtensionType && this.var_ScalableFlag == audioSpecificConfig.var_ScalableFlag && Arrays.equals(this.configBytes, audioSpecificConfig.configBytes);
    }

    public int getChannelConfiguration() {
        return this.channelConfiguration;
    }

    public byte[] getConfigBytes() {
        return serializeConfigBytes().array();
    }

    @Override // org.mp4parser.boxes.iso14496.part1.objectdescriptors.BaseDescriptor
    public int getContentSize() {
        int i10 = this.originalAudioObjectType > 30 ? 11 : 5;
        int i11 = i10 + 4;
        if (this.samplingFrequencyIndex == 15) {
            i11 = i10 + 28;
        }
        int i12 = i11 + 4;
        int i13 = this.audioObjectType;
        if (i13 == 5 || i13 == 29) {
            i12 = i11 + 8;
            if (this.extensionSamplingFrequencyIndex == 15) {
                i12 = i11 + 32;
            }
        }
        if (i13 == 22) {
            i12 += 4;
        }
        if (this.gaSpecificConfig) {
            i12 += gaSpecificConfigSize();
        }
        int i14 = this.outerSyncExtensionType;
        if (i14 >= 0) {
            int i15 = i12 + 11;
            if (i14 == 695) {
                int i16 = i12 + 16;
                int i17 = this.extensionAudioObjectType;
                if (i17 > 30) {
                    i16 = i12 + 22;
                }
                if (i17 == 5) {
                    i12 = i16 + 1;
                    if (this.sbrPresentFlag) {
                        i12 = i16 + 5;
                        if (this.extensionSamplingFrequencyIndex == 15) {
                            i12 = i16 + 29;
                        }
                        int i18 = this.innerSyncExtensionType;
                        if (i18 >= 0) {
                            i12 = i18 == 1352 ? i12 + 12 : i12 + 11;
                        }
                    }
                } else {
                    i12 = i16;
                }
                if (i17 == 22) {
                    int i19 = i12 + 1;
                    if (this.sbrPresentFlag) {
                        i19 = i12 + 5;
                        if (this.extensionSamplingFrequencyIndex == 15) {
                            i19 = i12 + 29;
                        }
                    }
                    i12 = i19 + 4;
                }
            } else {
                i12 = i15;
            }
        }
        return (int) Math.ceil(i12 / 8.0d);
    }

    public int getExtensionAudioObjectType() {
        return this.extensionAudioObjectType;
    }

    public int getExtensionSamplingFrequency() {
        int i10 = this.extensionSamplingFrequencyIndex;
        return i10 == 15 ? this.extensionSamplingFrequency : samplingFrequencyIndexMap.get(Integer.valueOf(i10)).intValue();
    }

    public int getSamplingFrequency() {
        int i10 = this.samplingFrequencyIndex;
        return i10 == 15 ? this.samplingFrequency : samplingFrequencyIndexMap.get(Integer.valueOf(i10)).intValue();
    }

    public int hashCode() {
        byte[] bArr = this.configBytes;
        return ((((((((((((((((((((((((((((((((((((((((((((((((((((((((((((((((((((((((((((((((((((bArr != null ? Arrays.hashCode(bArr) : 0) * 31) + this.audioObjectType) * 31) + this.samplingFrequencyIndex) * 31) + this.samplingFrequency) * 31) + this.channelConfiguration) * 31) + this.extensionAudioObjectType) * 31) + (this.sbrPresentFlag ? 1 : 0)) * 31) + (this.psPresentFlag ? 1 : 0)) * 31) + this.extensionSamplingFrequencyIndex) * 31) + this.extensionSamplingFrequency) * 31) + this.extensionChannelConfiguration) * 31) + this.sacPayloadEmbedding) * 31) + this.fillBits) * 31) + this.epConfig) * 31) + this.directMapping) * 31) + this.syncExtensionType) * 31) + this.frameLengthFlag) * 31) + this.dependsOnCoreCoder) * 31) + this.coreCoderDelay) * 31) + this.extensionFlag) * 31) + this.layerNr) * 31) + this.numOfSubFrame) * 31) + this.layer_length) * 31) + (this.aacSectionDataResilienceFlag ? 1 : 0)) * 31) + (this.aacScalefactorDataResilienceFlag ? 1 : 0)) * 31) + (this.aacSpectralDataResilienceFlag ? 1 : 0)) * 31) + this.extensionFlag3) * 31) + (this.gaSpecificConfig ? 1 : 0)) * 31) + this.isBaseLayer) * 31) + this.paraMode) * 31) + this.paraExtensionFlag) * 31) + this.hvxcVarMode) * 31) + this.hvxcRateMode) * 31) + this.erHvxcExtensionFlag) * 31) + this.var_ScalableFlag) * 31) + this.hilnQuantMode) * 31) + this.hilnMaxNumLine) * 31) + this.hilnSampleRateCode) * 31) + this.hilnFrameLength) * 31) + this.hilnContMode) * 31) + this.hilnEnhaLayer) * 31) + this.hilnEnhaQuantMode) * 31) + (this.parametricSpecificConfig ? 1 : 0);
    }

    @Override // org.mp4parser.boxes.iso14496.part1.objectdescriptors.BaseDescriptor
    public void parseDetail(ByteBuffer byteBuffer) throws IOException {
        this.parsed = true;
        ByteBuffer slice = byteBuffer.slice();
        slice.limit(this.sizeOfInstance);
        byteBuffer.position(byteBuffer.position() + this.sizeOfInstance);
        byte[] bArr = new byte[this.sizeOfInstance];
        this.configBytes = bArr;
        slice.get(bArr);
        slice.rewind();
        BitReaderBuffer bitReaderBuffer = new BitReaderBuffer(slice);
        int audioObjectType = getAudioObjectType(bitReaderBuffer);
        this.audioObjectType = audioObjectType;
        this.originalAudioObjectType = audioObjectType;
        int readBits = bitReaderBuffer.readBits(4);
        this.samplingFrequencyIndex = readBits;
        if (readBits == 15) {
            this.samplingFrequency = bitReaderBuffer.readBits(24);
        }
        this.channelConfiguration = bitReaderBuffer.readBits(4);
        int i10 = this.audioObjectType;
        if (i10 == 5 || i10 == 29) {
            this.extensionAudioObjectType = 5;
            this.sbrPresentFlag = true;
            if (i10 == 29) {
                this.psPresentFlag = true;
            }
            int readBits2 = bitReaderBuffer.readBits(4);
            this.extensionSamplingFrequencyIndex = readBits2;
            if (readBits2 == 15) {
                this.extensionSamplingFrequency = bitReaderBuffer.readBits(24);
            }
            int audioObjectType2 = getAudioObjectType(bitReaderBuffer);
            this.audioObjectType = audioObjectType2;
            if (audioObjectType2 == 22) {
                this.extensionChannelConfiguration = bitReaderBuffer.readBits(4);
            }
        } else {
            this.extensionAudioObjectType = 0;
        }
        int i11 = this.audioObjectType;
        switch (i11) {
            case 1:
            case 2:
            case 3:
            case 4:
            case 6:
            case 7:
            case 17:
            case 19:
            case 20:
            case 21:
            case 22:
            case 23:
                parseGaSpecificConfig(this.samplingFrequencyIndex, this.channelConfiguration, i11, bitReaderBuffer);
                break;
            case 8:
                throw new UnsupportedOperationException("can't parse CelpSpecificConfig yet");
            case 9:
                throw new UnsupportedOperationException("can't parse HvxcSpecificConfig yet");
            case 12:
                throw new UnsupportedOperationException("can't parse TTSSpecificConfig yet");
            case 13:
            case 14:
            case 15:
            case 16:
                throw new UnsupportedOperationException("can't parse StructuredAudioSpecificConfig yet");
            case BuildConfig.MIN_SDK_VERSION /* 24 */:
                throw new UnsupportedOperationException("can't parse ErrorResilientCelpSpecificConfig yet");
            case AvailableCode.ERROR_ON_ACTIVITY_RESULT /* 25 */:
                throw new UnsupportedOperationException("can't parse ErrorResilientHvxcSpecificConfig yet");
            case AvailableCode.ERROR_NO_ACTIVITY /* 26 */:
            case AvailableCode.USER_IGNORE_PREVIOUS_POPUP /* 27 */:
                parseParametricSpecificConfig(this.samplingFrequencyIndex, this.channelConfiguration, i11, bitReaderBuffer);
                break;
            case AvailableCode.APP_IS_BACKGROUND_OR_LOCKED /* 28 */:
                throw new UnsupportedOperationException("can't parse SSCSpecificConfig yet");
            case AvailableCode.USER_ALREADY_KNOWS_SERVICE_UNAVAILABLE /* 30 */:
                this.sacPayloadEmbedding = bitReaderBuffer.readBits(1);
                throw new UnsupportedOperationException("can't parse SpatialSpecificConfig yet");
            case MaterialButton.ICON_GRAVITY_TEXT_TOP /* 32 */:
            case BuildConfig.TARGET_SDK_VERSION /* 33 */:
            case 34:
                throw new UnsupportedOperationException("can't parse MPEG_1_2_SpecificConfig yet");
            case 35:
                throw new UnsupportedOperationException("can't parse DSTSpecificConfig yet");
            case 36:
                this.fillBits = bitReaderBuffer.readBits(5);
                throw new UnsupportedOperationException("can't parse ALSSpecificConfig yet");
            case 37:
            case 38:
                throw new UnsupportedOperationException("can't parse SLSSpecificConfig yet");
            case 39:
                this.eldSpecificConfig = new ELDSpecificConfig(this.channelConfiguration, bitReaderBuffer);
                break;
            case 40:
            case 41:
                throw new UnsupportedOperationException("can't parse SymbolicMusicSpecificConfig yet");
        }
        int i12 = this.audioObjectType;
        if (i12 != 17 && i12 != 39) {
            switch (i12) {
            }
            if (this.extensionAudioObjectType != 5 || bitReaderBuffer.remainingBits() < 16) {
            }
            int readBits3 = bitReaderBuffer.readBits(11);
            this.syncExtensionType = readBits3;
            this.outerSyncExtensionType = readBits3;
            if (readBits3 == 695) {
                int audioObjectType3 = getAudioObjectType(bitReaderBuffer);
                this.extensionAudioObjectType = audioObjectType3;
                if (audioObjectType3 == 5) {
                    boolean readBool = bitReaderBuffer.readBool();
                    this.sbrPresentFlag = readBool;
                    if (readBool) {
                        int readBits4 = bitReaderBuffer.readBits(4);
                        this.extensionSamplingFrequencyIndex = readBits4;
                        if (readBits4 == 15) {
                            this.extensionSamplingFrequency = bitReaderBuffer.readBits(24);
                        }
                        if (bitReaderBuffer.remainingBits() >= 12) {
                            int readBits5 = bitReaderBuffer.readBits(11);
                            this.syncExtensionType = readBits5;
                            this.innerSyncExtensionType = readBits5;
                            if (readBits5 == 1352) {
                                this.psPresentFlag = bitReaderBuffer.readBool();
                            }
                        }
                    }
                }
                if (this.extensionAudioObjectType == 22) {
                    boolean readBool2 = bitReaderBuffer.readBool();
                    this.sbrPresentFlag = readBool2;
                    if (readBool2) {
                        int readBits6 = bitReaderBuffer.readBits(4);
                        this.extensionSamplingFrequencyIndex = readBits6;
                        if (readBits6 == 15) {
                            this.extensionSamplingFrequency = bitReaderBuffer.readBits(24);
                        }
                    }
                    this.extensionChannelConfiguration = bitReaderBuffer.readBits(4);
                    return;
                }
                return;
            }
            return;
        }
        int readBits7 = bitReaderBuffer.readBits(2);
        this.epConfig = readBits7;
        if (readBits7 == 2 || readBits7 == 3) {
            throw new UnsupportedOperationException("can't parse ErrorProtectionSpecificConfig yet");
        }
        if (readBits7 == 3) {
            int readBits8 = bitReaderBuffer.readBits(1);
            this.directMapping = readBits8;
            if (readBits8 == 0) {
                throw new RuntimeException("not implemented");
            }
        }
        if (this.extensionAudioObjectType != 5) {
        }
    }

    @Override // org.mp4parser.boxes.iso14496.part1.objectdescriptors.BaseDescriptor
    public ByteBuffer serialize() {
        ByteBuffer allocate = ByteBuffer.allocate(getSize());
        a.J(this.tag, allocate);
        writeSize(allocate, getContentSize());
        allocate.put(serializeConfigBytes());
        return (ByteBuffer) allocate.rewind();
    }

    /* JADX WARN: Removed duplicated region for block: B:48:0x011b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.nio.ByteBuffer serializeConfigBytes() {
        /*
            Method dump skipped, instructions count: 500
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: org.mp4parser.boxes.iso14496.part1.objectdescriptors.AudioSpecificConfig.serializeConfigBytes():java.nio.ByteBuffer");
    }

    public void setAudioObjectType(int i10) {
        this.audioObjectType = i10;
    }

    public void setChannelConfiguration(int i10) {
        this.channelConfiguration = i10;
    }

    public void setOriginalAudioObjectType(int i10) {
        this.originalAudioObjectType = i10;
    }

    public void setSamplingFrequency(int i10) {
        this.samplingFrequency = i10;
    }

    public void setSamplingFrequencyIndex(int i10) {
        this.samplingFrequencyIndex = i10;
    }

    @Override // org.mp4parser.boxes.iso14496.part1.objectdescriptors.BaseDescriptor
    public String toString() {
        StringBuilder sb2 = new StringBuilder("AudioSpecificConfig{configBytes=");
        sb2.append(a.i(0, this.configBytes));
        sb2.append(", audioObjectType=");
        sb2.append(this.audioObjectType);
        sb2.append(" (");
        sb2.append(audioObjectTypeMap.get(Integer.valueOf(this.audioObjectType)));
        sb2.append("), samplingFrequencyIndex=");
        sb2.append(this.samplingFrequencyIndex);
        sb2.append(" (");
        sb2.append(samplingFrequencyIndexMap.get(Integer.valueOf(this.samplingFrequencyIndex)));
        sb2.append("), samplingFrequency=");
        sb2.append(this.samplingFrequency);
        sb2.append(", channelConfiguration=");
        sb2.append(this.channelConfiguration);
        if (this.extensionAudioObjectType > 0) {
            sb2.append(", extensionAudioObjectType=");
            sb2.append(this.extensionAudioObjectType);
            sb2.append(" (");
            sb2.append(audioObjectTypeMap.get(Integer.valueOf(this.extensionAudioObjectType)));
            sb2.append("), sbrPresentFlag=");
            sb2.append(this.sbrPresentFlag);
            sb2.append(", psPresentFlag=");
            sb2.append(this.psPresentFlag);
            sb2.append(", extensionSamplingFrequencyIndex=");
            sb2.append(this.extensionSamplingFrequencyIndex);
            sb2.append(" (");
            sb2.append(samplingFrequencyIndexMap.get(Integer.valueOf(this.extensionSamplingFrequencyIndex)));
            sb2.append("), extensionSamplingFrequency=");
            sb2.append(this.extensionSamplingFrequency);
            sb2.append(", extensionChannelConfiguration=");
            sb2.append(this.extensionChannelConfiguration);
        }
        sb2.append(", syncExtensionType=");
        sb2.append(this.syncExtensionType);
        if (this.gaSpecificConfig) {
            sb2.append(", frameLengthFlag=");
            sb2.append(this.frameLengthFlag);
            sb2.append(", dependsOnCoreCoder=");
            sb2.append(this.dependsOnCoreCoder);
            sb2.append(", coreCoderDelay=");
            sb2.append(this.coreCoderDelay);
            sb2.append(", extensionFlag=");
            sb2.append(this.extensionFlag);
            sb2.append(", layerNr=");
            sb2.append(this.layerNr);
            sb2.append(", numOfSubFrame=");
            sb2.append(this.numOfSubFrame);
            sb2.append(", layer_length=");
            sb2.append(this.layer_length);
            sb2.append(", aacSectionDataResilienceFlag=");
            sb2.append(this.aacSectionDataResilienceFlag);
            sb2.append(", aacScalefactorDataResilienceFlag=");
            sb2.append(this.aacScalefactorDataResilienceFlag);
            sb2.append(", aacSpectralDataResilienceFlag=");
            sb2.append(this.aacSpectralDataResilienceFlag);
            sb2.append(", extensionFlag3=");
            sb2.append(this.extensionFlag3);
        }
        if (this.parametricSpecificConfig) {
            sb2.append(", isBaseLayer=");
            sb2.append(this.isBaseLayer);
            sb2.append(", paraMode=");
            sb2.append(this.paraMode);
            sb2.append(", paraExtensionFlag=");
            sb2.append(this.paraExtensionFlag);
            sb2.append(", hvxcVarMode=");
            sb2.append(this.hvxcVarMode);
            sb2.append(", hvxcRateMode=");
            sb2.append(this.hvxcRateMode);
            sb2.append(", erHvxcExtensionFlag=");
            sb2.append(this.erHvxcExtensionFlag);
            sb2.append(", var_ScalableFlag=");
            sb2.append(this.var_ScalableFlag);
            sb2.append(", hilnQuantMode=");
            sb2.append(this.hilnQuantMode);
            sb2.append(", hilnMaxNumLine=");
            sb2.append(this.hilnMaxNumLine);
            sb2.append(", hilnSampleRateCode=");
            sb2.append(this.hilnSampleRateCode);
            sb2.append(", hilnFrameLength=");
            sb2.append(this.hilnFrameLength);
            sb2.append(", hilnContMode=");
            sb2.append(this.hilnContMode);
            sb2.append(", hilnEnhaLayer=");
            sb2.append(this.hilnEnhaLayer);
            sb2.append(", hilnEnhaQuantMode=");
            sb2.append(this.hilnEnhaQuantMode);
        }
        sb2.append('}');
        return sb2.toString();
    }

    public int getAudioObjectType() {
        return this.audioObjectType;
    }
}
