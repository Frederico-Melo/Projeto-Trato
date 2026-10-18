#include <stdio.h>
#include <string.h>

#define TAM 100

typedef struct {
    char nome[TAM];
    char senha[TAM];
    char email[TAM];
    char telefone[TAM];
} Usuario;

void ler(const char *prompt, char *dest) {   // * adicionado
    printf("%s", prompt);
    fgets(dest, TAM, stdin);
    dest[strcspn(dest, "\n")] = '\0';
}

int email_valido(const char *e) {            // * adicionado
    const char *a = strchr(e, '@');          // * adicionado
    return a && strchr(a, '.') && a != e;
}

int main() {
    Usuario u;
    char conf[TAM];

    printf("\n=== TRATO - Cadastro ===\n\n");

    /* Nome */
    do {
        ler("Nome/Usuario: ", u.nome);
        if (strlen(u.nome) < 3)
            printf("  Minimo 3 caracteres.\n");
    } while (strlen(u.nome) < 3);

    // Senha
    do {
        ler("Senha: ", u.senha);
        if (strlen(u.senha) < 6)
            printf("  Minimo 6 caracteres.\n");
    } while (strlen(u.senha) < 6);

    do {
        ler("Confirme a senha: ", conf);
        if (strcmp(u.senha, conf) != 0)
            printf("  Senhas nao coincidem.\n");
    } while (strcmp(u.senha, conf) != 0);

    // Email
    do {
        ler("E-mail: ", u.email);
        if (!email_valido(u.email))
            printf("  E-mail invalido.\n");
    } while (!email_valido(u.email));

    do {
        ler("Confirme o e-mail: ", conf);
        if (strcmp(u.email, conf) != 0)
            printf("  E-mails nao coincidem.\n");
    } while (strcmp(u.email, conf) != 0);

    // Telefone
    do {
        ler("Telefone: ", u.telefone);
        if (strlen(u.telefone) < 8)
            printf("  Minimo 8 digitos.\n");
    } while (strlen(u.telefone) < 8);

    /* Resultado */
    printf("\n--- Cadastro realizado! ---\n");
    printf("Usuario : %s\n", u.nome);
    printf("E-mail  : %s\n", u.email);
    printf("Telefone: %s\n", u.telefone);

    return 0;
}
