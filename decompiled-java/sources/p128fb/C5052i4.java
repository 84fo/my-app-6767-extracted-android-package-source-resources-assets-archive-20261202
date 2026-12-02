package p128fb;

import java.io.IOException;
import java.util.ArrayDeque;
import java.util.Deque;

/* JADX INFO: renamed from: fb.i4 */
/* JADX INFO: loaded from: classes.dex */
public final class C5052i4 {

    /* JADX INFO: renamed from: a */
    public final Deque f20271a = new ArrayDeque(16);

    public C5052i4(boolean z10) {
    }

    /* JADX INFO: renamed from: a */
    public static C5052i4 m23953a() {
        return new C5052i4(false);
    }

    /* JADX INFO: renamed from: b */
    public final void m23954b() throws IOException {
        if (!this.f20271a.isEmpty()) {
            throw new IOException(String.format("data item not completed, stackSize: %s scope: %s", Integer.valueOf(this.f20271a.size()), Long.valueOf(m23960h())));
        }
    }

    /* JADX INFO: renamed from: c */
    public final void m23955c() throws IOException {
        long jM23960h = m23960h();
        if (jM23960h >= 0) {
            throw new IOException(String.format("expected indefinite length scope but found %s", Long.valueOf(jM23960h)));
        }
        if (jM23960h == -5) {
            throw new IOException("expected a value for dangling key in indefinite-length map");
        }
        this.f20271a.pop();
    }

    /* JADX INFO: renamed from: d */
    public final void m23956d() throws IOException {
        long jM23960h = m23960h();
        if (jM23960h != -1) {
            if (jM23960h != -2) {
                return;
            } else {
                jM23960h = -2;
            }
        }
        throw new IOException(String.format("expected non-string scope but found %s", Long.valueOf(jM23960h)));
    }

    /* JADX INFO: renamed from: e */
    public final void m23957e(long j10) throws IOException {
        long jM23960h = m23960h();
        if (jM23960h != j10) {
            if (jM23960h != -1) {
                if (jM23960h != -2) {
                    return;
                } else {
                    jM23960h = -2;
                }
            }
            throw new IOException(String.format("expected non-string scope or scope %s but found %s", Long.valueOf(j10), Long.valueOf(jM23960h)));
        }
    }

    /* JADX INFO: renamed from: f */
    public final void m23958f() {
        long jM23960h = m23960h();
        if (jM23960h == 1) {
            this.f20271a.pop();
            return;
        }
        if (jM23960h > 1) {
            m23961i(jM23960h - 1);
        } else if (jM23960h == -4) {
            m23961i(-5L);
        } else if (jM23960h == -5) {
            m23961i(-4L);
        }
    }

    /* JADX INFO: renamed from: g */
    public final void m23959g(long j10) {
        this.f20271a.push(Long.valueOf(j10));
    }

    /* JADX INFO: renamed from: h */
    public final long m23960h() {
        if (this.f20271a.isEmpty()) {
            return 0L;
        }
        return ((Long) this.f20271a.peek()).longValue();
    }

    /* JADX INFO: renamed from: i */
    public final void m23961i(long j10) {
        this.f20271a.pop();
        this.f20271a.push(Long.valueOf(j10));
    }
}
