export interface MyUserDTOResponse {
    name: string;
    surname: string;
    email: string;
    username: string;
    roles: string[];
    description?: string;
    image?: Uint8Array;
}
