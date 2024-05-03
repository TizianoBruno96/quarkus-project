export interface MyUserDTORequest {
    name: string;
    surname: string;
    email: string;
    username: string;
    password: string;
    roles: string[];
    description?: string;
    image?: Uint8Array;
}
