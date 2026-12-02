package p608z0;

import android.graphics.Rect;
import android.util.Size;
import java.util.UUID;

/* JADX INFO: renamed from: z0.b */
/* JADX INFO: loaded from: classes.dex */
public final class C13633b extends AbstractC13637f {

    /* JADX INFO: renamed from: a */
    public final UUID f49747a;

    /* JADX INFO: renamed from: b */
    public final int f49748b;

    /* JADX INFO: renamed from: c */
    public final int f49749c;

    /* JADX INFO: renamed from: d */
    public final Rect f49750d;

    /* JADX INFO: renamed from: e */
    public final Size f49751e;

    /* JADX INFO: renamed from: f */
    public final int f49752f;

    /* JADX INFO: renamed from: g */
    public final boolean f49753g;

    /* JADX INFO: renamed from: h */
    public final boolean f49754h;

    public C13633b(UUID uuid, int i10, int i11, Rect rect, Size size, int i12, boolean z10, boolean z11) {
        if (uuid == null) {
            throw new NullPointerException("Null getUuid");
        }
        this.f49747a = uuid;
        this.f49748b = i10;
        this.f49749c = i11;
        if (rect == null) {
            throw new NullPointerException("Null getCropRect");
        }
        this.f49750d = rect;
        if (size == null) {
            throw new NullPointerException("Null getSize");
        }
        this.f49751e = size;
        this.f49752f = i12;
        this.f49753g = z10;
        this.f49754h = z11;
    }

    @Override // p608z0.AbstractC13637f
    /* JADX INFO: renamed from: a */
    public Rect mo51860a() {
        return this.f49750d;
    }

    @Override // p608z0.AbstractC13637f
    /* JADX INFO: renamed from: b */
    public int mo51861b() {
        return this.f49749c;
    }

    @Override // p608z0.AbstractC13637f
    /* JADX INFO: renamed from: c */
    public int mo51862c() {
        return this.f49752f;
    }

    @Override // p608z0.AbstractC13637f
    /* JADX INFO: renamed from: d */
    public Size mo51863d() {
        return this.f49751e;
    }

    @Override // p608z0.AbstractC13637f
    /* JADX INFO: renamed from: e */
    public int mo51864e() {
        return this.f49748b;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof AbstractC13637f) {
            AbstractC13637f abstractC13637f = (AbstractC13637f) obj;
            if (this.f49747a.equals(abstractC13637f.mo51865f()) && this.f49748b == abstractC13637f.mo51864e() && this.f49749c == abstractC13637f.mo51861b() && this.f49750d.equals(abstractC13637f.mo51860a()) && this.f49751e.equals(abstractC13637f.mo51863d()) && this.f49752f == abstractC13637f.mo51862c() && this.f49753g == abstractC13637f.mo51866g() && this.f49754h == abstractC13637f.mo51867k()) {
                return true;
            }
        }
        return false;
    }

    @Override // p608z0.AbstractC13637f
    /* JADX INFO: renamed from: f */
    public UUID mo51865f() {
        return this.f49747a;
    }

    @Override // p608z0.AbstractC13637f
    /* JADX INFO: renamed from: g */
    public boolean mo51866g() {
        return this.f49753g;
    }

    public int hashCode() {
        return ((((((((((((((this.f49747a.hashCode() ^ 1000003) * 1000003) ^ this.f49748b) * 1000003) ^ this.f49749c) * 1000003) ^ this.f49750d.hashCode()) * 1000003) ^ this.f49751e.hashCode()) * 1000003) ^ this.f49752f) * 1000003) ^ (this.f49753g ? 1231 : 1237)) * 1000003) ^ (this.f49754h ? 1231 : 1237);
    }

    @Override // p608z0.AbstractC13637f
    /* JADX INFO: renamed from: k */
    public boolean mo51867k() {
        return this.f49754h;
    }

    public String toString() {
        return "OutConfig{getUuid=" + this.f49747a + ", getTargets=" + this.f49748b + ", getFormat=" + this.f49749c + ", getCropRect=" + this.f49750d + ", getSize=" + this.f49751e + ", getRotationDegrees=" + this.f49752f + ", isMirroring=" + this.f49753g + ", shouldRespectInputCropRect=" + this.f49754h + "}";
    }
}
