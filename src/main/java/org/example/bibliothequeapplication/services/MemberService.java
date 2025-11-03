package org.example.bibliothequeapplication.services;

import org.example.bibliothequeapplication.entities.Member;
import org.example.bibliothequeapplication.iservices.IMemberService;
import org.example.bibliothequeapplication.repositories.MemberRepository;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;
import java.time.LocalDate;
import java.util.List;

@Service
@AllArgsConstructor
public class MemberService implements IMemberService {
    private final MemberRepository memberRepository;

    @Override
    public Member createMember(Member member) {
        if (memberRepository.existsByEmail(member.getEmail())) {
            throw new RuntimeException("Email déjà utilisé");
        }
        member.setRegistrationDate(LocalDate.now());
        return memberRepository.save(member);
    }

    @Override
    public List<Member> getAllMembers() {
        return memberRepository.findAll();
    }

    @Override
    public Member getMemberById(Long id) {
        return memberRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Membre non trouvé"));
    }

    @Override
    public Member updateMemberById(Long id, Member member) {
        Member existing = getMemberById(id);
        existing.setName(member.getName());
        existing.setEmail(member.getEmail());
        existing.setPhoneNumber(member.getPhoneNumber());
        return memberRepository.save(existing);
    }

    @Override
    public String deleteMemberById(Long id) {
        memberRepository.deleteById(id);
        return "Membre supprimé";
    }
}

