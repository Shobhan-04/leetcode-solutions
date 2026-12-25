class Solution:
    def decodeMessage(self, key: str, message: str) -> str:
        '''
            Time complexity = O(n + m), 
            Space complexity = O(26) = O(1) -> Auxiliary space for the char_dict (26 characters).
        '''

        m, n = len(key), len(message)
        char_dict = dict() 

        decoded_char = ord('a')

        for i in range(m) :
            key_ch = key[i]

            if(key_ch != ' ' and key_ch not in char_dict) :
                char_dict[key_ch] = chr(decoded_char)
                decoded_char += 1

        plain_text = []

        for i in range(n) :
            message_ch = message[i]

            if(message_ch == ' ') :
                plain_text.append(' ')
            elif(message_ch != ' ') :
                plain_text.append(char_dict.get(message_ch))
        
        return "".join(plain_text)