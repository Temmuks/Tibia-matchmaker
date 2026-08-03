const apiUrl = import.meta.env.VITE_API_URL ?? "";

const getCharacter = async (name: string) => {
  const response = await fetch(`${apiUrl}/v4/character/${name}`);
  const data: any = await response.json();
  return data;
};

export default {
  getCharacter,
};
