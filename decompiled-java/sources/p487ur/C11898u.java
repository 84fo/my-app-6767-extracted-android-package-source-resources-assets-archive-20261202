package p487ur;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import com.withpersona.sdk2.inquiry.shared.p054ui.PersonaTextView;
import p346or.C9771g;
import p438s5.InterfaceC10880a;

/* JADX INFO: renamed from: ur.u */
/* JADX INFO: loaded from: classes3.dex */
public final class C11898u implements InterfaceC10880a {

    /* JADX INFO: renamed from: a */
    @NonNull
    public final PersonaTextView f43622a;

    /* JADX INFO: renamed from: b */
    @NonNull
    public final PersonaTextView f43623b;

    public C11898u(@NonNull PersonaTextView personaTextView, @NonNull PersonaTextView personaTextView2) {
        this.f43622a = personaTextView;
        this.f43623b = personaTextView2;
    }

    @NonNull
    /* JADX INFO: renamed from: a */
    public static C11898u m46049a(@NonNull View view) {
        if (view == null) {
            throw new NullPointerException("rootView");
        }
        PersonaTextView personaTextView = (PersonaTextView) view;
        return new C11898u(personaTextView, personaTextView);
    }

    @NonNull
    /* JADX INFO: renamed from: c */
    public static C11898u m46050c(@NonNull LayoutInflater layoutInflater) {
        return m46051d(layoutInflater, null, false);
    }

    @NonNull
    /* JADX INFO: renamed from: d */
    public static C11898u m46051d(@NonNull LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z10) {
        View viewInflate = layoutInflater.inflate(C9771g.f36836v, viewGroup, false);
        if (z10) {
            viewGroup.addView(viewInflate);
        }
        return m46049a(viewInflate);
    }

    @Override // p438s5.InterfaceC10880a
    @NonNull
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public PersonaTextView getRoot() {
        return this.f43622a;
    }
}
