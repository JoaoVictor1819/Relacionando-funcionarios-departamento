package empresa.spring.jpa.entity.funcionarios;


import empresa.spring.jpa.dto.funcionariosDto.FuncionariosRequestDto;
import empresa.spring.jpa.entity.Roles.RolesEntity;
import empresa.spring.jpa.entity.departamento.DepartamentoEntity;
import empresa.spring.jpa.entity.endereco.EnderecoEntity;
import empresa.spring.jpa.entity.projetos.ProjetoEntity;
import jakarta.persistence.*;
import lombok.*;
import org.hibernate.annotations.CreationTimestamp;
import org.jspecify.annotations.Nullable;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;

import java.time.LocalDateTime;
import java.util.Collection;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

@Entity
@Table(name = "funcionarios")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@ToString
@Builder
public class FuncionarioEntity implements UserDetails {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    public Long id;

    @Column(name = "Data_Criacao_Funcionario")
    @CreationTimestamp
    public LocalDateTime dataCriacaoFuncionario = LocalDateTime.now();

    @Column(name = "Nome_Funcionario")
    public String nome;

    @Column(name = "Idade_Funcionario")
    public Long idade;

    @Column(name = "Email_Funcionario", unique = true)
    public String email;

    @Column(name = "Senha_Funcionario", length = 18, unique = true)
    public String senha;


    @OneToOne(cascade =  CascadeType.ALL, fetch = FetchType.LAZY)
    @JoinColumn(name = "endereco_id")
    public EnderecoEntity endereco;

    @ManyToOne(fetch = FetchType.LAZY, cascade = CascadeType.ALL)
    @JoinColumn(name = "departamento_id")
    public DepartamentoEntity departamento;


    @ManyToMany(mappedBy = "funcionario",fetch = FetchType.LAZY)
    public Set<ProjetoEntity> projeto = new HashSet<>();

    @ManyToMany(fetch = FetchType.EAGER)
    @JoinTable(
            name = "funcionario_roles",
            joinColumns = @JoinColumn(name = "funcionario_id"),
            inverseJoinColumns = @JoinColumn(name = "roles_id"))
    public Set<RolesEntity> roles = new HashSet<>();

    public FuncionarioEntity(FuncionariosRequestDto dto) {
        this.nome = dto.nome;
        this.idade = dto.idade;
        this.email = dto.email;
        this.senha = dto.senha;
    }

    @Override
    public Collection<? extends GrantedAuthority> getAuthorities() {
        return roles;
    }

    @Override
    public @Nullable String getPassword() {
        return senha;
    }

    @Override
    public String getUsername() {
        return email;
    }

    @Override
    public boolean isAccountNonExpired() {
        return UserDetails.super.isAccountNonExpired();
    }

    @Override
    public boolean isAccountNonLocked() {
        return UserDetails.super.isAccountNonLocked();
    }

    @Override
    public boolean isCredentialsNonExpired() {
        return UserDetails.super.isCredentialsNonExpired();
    }

    @Override
    public boolean isEnabled() {
        return UserDetails.super.isEnabled();
    }
}
