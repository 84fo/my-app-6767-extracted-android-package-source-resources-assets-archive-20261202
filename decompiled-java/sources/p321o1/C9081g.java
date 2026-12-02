package p321o1;

import android.util.Range;
import android.util.Size;
import androidx.camera.video.internal.compat.quirk.MediaCodecInfoReportIncorrectInfoQuirk;
import java.util.HashSet;
import java.util.Set;
import p144g0.C5555r1;
import p234k1.C6944c;
import p283m1.InterfaceC7845r1;
import p549x2.C12778g;

/* JADX INFO: renamed from: o1.g */
/* JADX INFO: loaded from: classes.dex */
public class C9081g implements InterfaceC7845r1 {

    /* JADX INFO: renamed from: a */
    public final InterfaceC7845r1 f34566a;

    /* JADX INFO: renamed from: b */
    public final Range<Integer> f34567b;

    /* JADX INFO: renamed from: c */
    public final Range<Integer> f34568c;

    /* JADX INFO: renamed from: d */
    public final Set<Size> f34569d;

    public C9081g(InterfaceC7845r1 interfaceC7845r1) {
        HashSet hashSet = new HashSet();
        this.f34569d = hashSet;
        this.f34566a = interfaceC7845r1;
        int iMo32292f = interfaceC7845r1.mo32292f();
        this.f34567b = Range.create(Integer.valueOf(iMo32292f), Integer.valueOf(((int) Math.ceil(4096.0d / ((double) iMo32292f))) * iMo32292f));
        int iMo32290c = interfaceC7845r1.mo32290c();
        this.f34568c = Range.create(Integer.valueOf(iMo32290c), Integer.valueOf(((int) Math.ceil(2160.0d / ((double) iMo32290c))) * iMo32290c));
        hashSet.addAll(MediaCodecInfoReportIncorrectInfoQuirk.m1547g());
    }

    /* JADX INFO: renamed from: l */
    public static InterfaceC7845r1 m37123l(InterfaceC7845r1 interfaceC7845r1, Size size) {
        if (!(interfaceC7845r1 instanceof C9081g)) {
            if (C6944c.m29107b(MediaCodecInfoReportIncorrectInfoQuirk.class) != null) {
                interfaceC7845r1 = new C9081g(interfaceC7845r1);
            } else if (size != null && !interfaceC7845r1.m32299e(size.getWidth(), size.getHeight())) {
                C5555r1.m25300l("VideoEncoderInfoWrapper", String.format("Detected that the device does not support a size %s that should be valid in widths/heights = %s/%s", size, interfaceC7845r1.mo32295i(), interfaceC7845r1.mo32296j()));
                interfaceC7845r1 = new C9081g(interfaceC7845r1);
            }
        }
        if (size != null && (interfaceC7845r1 instanceof C9081g)) {
            ((C9081g) interfaceC7845r1).m37124k(size);
        }
        return interfaceC7845r1;
    }

    @Override // p283m1.InterfaceC7845r1
    /* JADX INFO: renamed from: a */
    public boolean mo32288a() {
        return this.f34566a.mo32288a();
    }

    @Override // p283m1.InterfaceC7845r1
    /* JADX INFO: renamed from: b */
    public Range<Integer> mo32289b(int i10) {
        C12778g.m48582b(this.f34568c.contains(Integer.valueOf(i10)) && i10 % this.f34566a.mo32290c() == 0, "Not supported height: " + i10 + " which is not in " + this.f34568c + " or can not be divided by alignment " + this.f34566a.mo32290c());
        return this.f34567b;
    }

    @Override // p283m1.InterfaceC7845r1
    /* JADX INFO: renamed from: c */
    public int mo32290c() {
        return this.f34566a.mo32290c();
    }

    @Override // p283m1.InterfaceC7845r1
    /* JADX INFO: renamed from: d */
    public boolean mo32291d(int i10, int i11) {
        if (this.f34566a.mo32291d(i10, i11)) {
            return true;
        }
        for (Size size : this.f34569d) {
            if (size.getWidth() == i10 && size.getHeight() == i11) {
                return true;
            }
        }
        return this.f34567b.contains(Integer.valueOf(i10)) && this.f34568c.contains(Integer.valueOf(i11)) && i10 % this.f34566a.mo32292f() == 0 && i11 % this.f34566a.mo32290c() == 0;
    }

    @Override // p283m1.InterfaceC7845r1
    /* JADX INFO: renamed from: f */
    public int mo32292f() {
        return this.f34566a.mo32292f();
    }

    @Override // p283m1.InterfaceC7845r1
    /* JADX INFO: renamed from: g */
    public Range<Integer> mo32293g() {
        return this.f34566a.mo32293g();
    }

    @Override // p283m1.InterfaceC7845r1
    /* JADX INFO: renamed from: h */
    public Range<Integer> mo32294h(int i10) {
        C12778g.m48582b(this.f34567b.contains(Integer.valueOf(i10)) && i10 % this.f34566a.mo32292f() == 0, "Not supported width: " + i10 + " which is not in " + this.f34567b + " or can not be divided by alignment " + this.f34566a.mo32292f());
        return this.f34568c;
    }

    @Override // p283m1.InterfaceC7845r1
    /* JADX INFO: renamed from: i */
    public Range<Integer> mo32295i() {
        return this.f34567b;
    }

    @Override // p283m1.InterfaceC7845r1
    /* JADX INFO: renamed from: j */
    public Range<Integer> mo32296j() {
        return this.f34568c;
    }

    /* JADX INFO: renamed from: k */
    public final void m37124k(Size size) {
        this.f34569d.add(size);
    }
}
