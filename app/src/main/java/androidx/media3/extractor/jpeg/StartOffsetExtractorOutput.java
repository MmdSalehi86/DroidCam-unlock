package androidx.media3.extractor.jpeg;

import androidx.media3.extractor.ExtractorOutput;
import androidx.media3.extractor.ForwardingSeekMap;
import androidx.media3.extractor.SeekMap;
import androidx.media3.extractor.SeekPoint;
import androidx.media3.extractor.TrackOutput;

/* JADX INFO: loaded from: classes.dex */
public final class StartOffsetExtractorOutput implements ExtractorOutput {

    /* JADX INFO: renamed from: ⲕº㯷E㭅c㥙rḮîᖀQᆬøㅒTᎷn㾂ÌⰉp㩯u㸴WᴽõⶎeჍUᗲÈᇸÉⲳÚភz, reason: contains not printable characters */
    public final ExtractorOutput f12060EcrQTnpuWeUz;

    /* JADX INFO: renamed from: 㿮ÃᗻÄἅïᱸÝỻh㳰ô㲋KᘚÏ㣗ÂḥqὸÍ㖦k㗀FⶤV㯽çჵOᕕÕᆞØ㳅XↀÞ, reason: contains not printable characters */
    public final long f12061hKqkFVOX;

    public StartOffsetExtractorOutput(long j, ExtractorOutput extractorOutput) {
        this.f12061hKqkFVOX = j;
        this.f12060EcrQTnpuWeUz = extractorOutput;
    }

    @Override // androidx.media3.extractor.ExtractorOutput
    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó */
    public TrackOutput mo9268RSAaYb(int i, int i2) {
        return this.f12060EcrQTnpuWeUz.mo9268RSAaYb(i, i2);
    }

    @Override // androidx.media3.extractor.ExtractorOutput
    /* JADX INFO: renamed from: ᙩé㳶úṊlㆰþᴷùむòⲭÿ㗛C㰾µᲆñ㝵åἓiἚx㽝mᣢË㭓ë㮃ᑛ㝷㛜㲎 */
    public void mo9269lCixm(final SeekMap seekMap) {
        this.f12060EcrQTnpuWeUz.mo9269lCixm(new ForwardingSeekMap(seekMap) { // from class: androidx.media3.extractor.jpeg.StartOffsetExtractorOutput.1
            @Override // androidx.media3.extractor.ForwardingSeekMap, androidx.media3.extractor.SeekMap
            /* JADX INFO: renamed from: 㗲YῗÐᦙb㡤Ó㒗L㑇d㕝Hⱡìᦁg㜈wᅔáᱮG㧞P㠪DὧjᶞÇᡃtᘋâᓨÛ㛿fᗆÁ㫼à㾟Zトè㡎ÙṖs㫆N */
            public SeekMap.SeekPoints mo11321YbLdHgwGPDjtfZsN(long j) {
                SeekMap.SeekPoints seekPointsMo11321YbLdHgwGPDjtfZsN = seekMap.mo11321YbLdHgwGPDjtfZsN(j);
                SeekPoint seekPoint = seekPointsMo11321YbLdHgwGPDjtfZsN.f11873zyhKqkFVOX;
                SeekPoint seekPoint2 = new SeekPoint(seekPoint.f11878zyhKqkFVOX, seekPoint.f11877EcrQTnpuWeUzy + StartOffsetExtractorOutput.this.f12061hKqkFVOX);
                SeekPoint seekPoint3 = seekPointsMo11321YbLdHgwGPDjtfZsN.f11872EcrQTnpuWeUzy;
                return new SeekMap.SeekPoints(seekPoint2, new SeekPoint(seekPoint3.f11878zyhKqkFVOX, seekPoint3.f11877EcrQTnpuWeUzy + StartOffsetExtractorOutput.this.f12061hKqkFVOX));
            }
        });
    }

    @Override // androidx.media3.extractor.ExtractorOutput
    /* JADX INFO: renamed from: ₙÔቘýḸRᅉSከAⴽÑ㣕a㠠ê㵆ãሁæᖣYᲱÐᥢbᚗÓ㡋Lⷓd㥫H㕬ì㻻g㺗wくáᇮGとP */
    public void mo9270RSAaYbLdHgwGP() {
        this.f12060EcrQTnpuWeUz.mo9270RSAaYbLdHgwGP();
    }
}
